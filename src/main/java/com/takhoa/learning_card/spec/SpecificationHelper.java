package com.takhoa.learning_card.spec;

import com.takhoa.learning_card.enums.Operation;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Expression;

public final class SpecificationHelper {

    private SpecificationHelper() {}

    /**
     * Build a Specification that compares a numeric field with a value using the given operation.
     * Returns null when value is null so callers can skip applying it.
     */
    public static <T> Specification<T> compareNumber(String field, Operation op, Number value) {
        if (value == null) return null;

        return (root, query, cb) -> {
            Expression<? extends Number> expr = root.get(field);
            // default to equals
            if (op == null || op == Operation.EQ) {
                return cb.equal(expr, value);
            }
            if (op == Operation.GT) {
                return cb.gt(expr, value);
            }
            if (op == Operation.GTE) {
                return cb.ge(expr, value);
            }
            if (op == Operation.LT) {
                return cb.lt(expr, value);
            }
            if (op == Operation.LTE) {
                return cb.le(expr, value);
            }
            // fallback to equals
            return cb.equal(expr, value);
        };
    }
}

