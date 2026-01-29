package com.takhoa.learning_card.enums;

import java.util.HashMap;
import java.util.Map;

public enum Operation {
    EQ, GT, GTE, LT, LTE;

    private static final Map<String, Operation> ALIASES = new HashMap<>();

    static {
        ALIASES.put("eq", EQ);
        ALIASES.put("=", EQ);
        ALIASES.put("equals", EQ);
        ALIASES.put("equal", EQ);

        ALIASES.put("gt", GT);
        ALIASES.put(">", GT);
        ALIASES.put("greater", GT);
        ALIASES.put("greater_than", GT);

        ALIASES.put("gte", GTE);
        ALIASES.put(">=", GTE);
        ALIASES.put("ge", GTE);
        ALIASES.put("greater_or_equal", GTE);

        ALIASES.put("lt", LT);
        ALIASES.put("<", LT);
        ALIASES.put("less", LT);
        ALIASES.put("less_than", LT);

        ALIASES.put("lte", LTE);
        ALIASES.put("<=", LTE);
        ALIASES.put("le", LTE);
        ALIASES.put("less_or_equal", LTE);

        // also map canonical names to themselves
        for (Operation op : Operation.values()) {
            ALIASES.put(op.name().toLowerCase(), op);
        }
    }

    public static Operation from(String s) {
        if (s == null) return null;
        return ALIASES.get(s.trim().toLowerCase());
    }

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
