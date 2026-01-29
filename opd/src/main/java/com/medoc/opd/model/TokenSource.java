package com.medoc.opd.model;

public enum TokenSource {
    EMERGENCY(0),
    PAID_PRIORITY(1),
    FOLLOW_UP(2),
    ONLINE_BOOKING(3),
    WALK_IN(4);

    private final int priority;

    TokenSource(int priority) {
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }
}
