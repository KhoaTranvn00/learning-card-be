package com.takhoa.learning_card.controller;

import com.takhoa.learning_card.dto.CardRequest;
import com.takhoa.learning_card.dto.CardResponse;
import com.takhoa.learning_card.service.CardService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cards")
public class CardController {

    private final CardService service;

    public CardController(CardService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public CardResponse create(@RequestBody CardRequest request) {
        return service.create(request);
    }

    // READ ALL - with filters, sorting and pagination
    @GetMapping
    public org.springframework.data.domain.Page<CardResponse> getAll(
            @org.springframework.web.bind.annotation.ModelAttribute com.takhoa.learning_card.dto.CardSearchCriteria criteria,
            Pageable pageable
    ) {
        return service.findAll(criteria, pageable);
    }

    // READ ONE
    @GetMapping("/{id}")
    public CardResponse getById(@PathVariable Long id) {
        return service.findById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public CardResponse update(@PathVariable Long id,
                       @RequestBody CardRequest request) {
        return service.update(id, request);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
