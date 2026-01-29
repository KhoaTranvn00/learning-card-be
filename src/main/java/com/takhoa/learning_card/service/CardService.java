package com.takhoa.learning_card.service;

import com.takhoa.learning_card.dto.CardRequest;
import com.takhoa.learning_card.dto.CardResponse;
import com.takhoa.learning_card.dto.CardSearchCriteria;
import com.takhoa.learning_card.entity.CardEntity;
import com.takhoa.learning_card.repository.CardRepository;
import com.takhoa.learning_card.mapper.CardMapper;
import com.takhoa.learning_card.enums.Operation;
import com.takhoa.learning_card.spec.SpecificationHelper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CardService {

    private final CardRepository repository;
    private final CardMapper mapper;

    public CardService(CardRepository repository, CardMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public CardResponse create(CardRequest req) {
        CardEntity card = mapper.toEntity(req);

        CardEntity saved = repository.save(card);
        return mapper.toResponse(saved);
    }

    public List<CardResponse> findAll() {
        return repository.findAll().stream()
            .map(mapper::toResponse)
            .collect(Collectors.toList());
    }

    public CardResponse findById(Long id) {
        CardEntity entity = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("CardEntity not found with id: " + id));
        return mapper.toResponse(entity);
    }

    public CardResponse update(Long id, CardRequest req) {
        CardEntity card = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("CardEntity not found with id: " + id));

        mapper.updateFromRequest(req, card);

        CardEntity saved = repository.save(card);
        return mapper.toResponse(saved);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("CardEntity not found with id: " + id);
        }
        repository.deleteById(id);
    }

    public Page<com.takhoa.learning_card.dto.CardResponse> findAll(com.takhoa.learning_card.dto.CardSearchCriteria criteria, Pageable pageable) {
        Specification<CardEntity> spec = (root, query, cb) -> cb.conjunction();

        String word = criteria.getWord();
        String category = criteria.getCategory();
        Integer level = criteria.getLevel();
        Operation levelOp = criteria.getLevelOp();
        Integer status = criteria.getStatus();
        Operation statusOp = criteria.getStatusOp();

        if (word != null && !word.isBlank()) {
            spec = spec.and((root, query, cb) -> cb.like(cb.lower(root.get("word")), "%" + word.toLowerCase() + "%"));
        }
        if (category != null && !category.isBlank()) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("category"), category));
        }

        Specification<CardEntity> levelSpec = SpecificationHelper.compareNumber("level", levelOp, level);
        if (levelSpec != null) {
            spec = spec.and(levelSpec);
        }

        Specification<CardEntity> statusSpec = SpecificationHelper.compareNumber("status", statusOp, status);
        if (statusSpec != null) {
            spec = spec.and(statusSpec);
        }

        return repository.findAll(spec, pageable).map(mapper::toResponse);
    }

}
