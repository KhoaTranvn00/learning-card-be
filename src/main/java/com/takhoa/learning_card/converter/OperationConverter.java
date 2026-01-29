package com.takhoa.learning_card.converter;

import com.takhoa.learning_card.enums.Operation;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class OperationConverter implements Converter<String, Operation> {
    @Override
    public Operation convert(String source) {
        if (source == null || source.isBlank()) return null;
        Operation op = Operation.from(source);
        if (op == null) {
            throw new IllegalArgumentException("Invalid operation value: " + source + ". Allowed: eq, gt, gte, lt, lte (or symbols like >, >=, <=, <)");
        }
        return op;
    }
}

