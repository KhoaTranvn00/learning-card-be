package com.takhoa.learning_card.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import com.takhoa.learning_card.entity.CardEntity;
import com.takhoa.learning_card.dto.CardResponse;
import com.takhoa.learning_card.dto.CardRequest;

@Mapper(componentModel = "spring")
public interface CardMapper {
    CardResponse toResponse(CardEntity entity);
    CardEntity toEntity(CardRequest request);
    void updateFromRequest(CardRequest request, @MappingTarget CardEntity entity);
}

