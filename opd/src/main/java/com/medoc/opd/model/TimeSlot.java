package com.medoc.opd.model;

import java.time.LocalTime;
import java.util.PriorityQueue;
import java.util.Queue;

public class TimeSlot {

    private final String slotId;
    private final LocalTime startTime;
    private final LocalTime endTime;
    private final int maxCapacity;

    private final PriorityQueue<Token> activeTokens = new PriorityQueue<>();
    private final Queue<Token> waitlist = new PriorityQueue<>();

    public TimeSlot(String slotId, LocalTime startTime,
                    LocalTime endTime, int maxCapacity) {
        this.slotId = slotId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.maxCapacity = maxCapacity;
    }

    public String getSlotId() {
        return slotId;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public PriorityQueue<Token> getActiveTokens() {
        return activeTokens;
    }

    public Queue<Token> getWaitlist() {
        return waitlist;
    }
}
