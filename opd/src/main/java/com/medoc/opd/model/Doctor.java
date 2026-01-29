package com.medoc.opd.model;

import java.util.ArrayList;
import java.util.List;

public class Doctor {

    private final String doctorId;
    private final String name;
    private final List<TimeSlot> slots = new ArrayList<>();

    public Doctor(String doctorId, String name) {
        this.doctorId = doctorId;
        this.name = name;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getName() {
        return name;
    }

    public List<TimeSlot> getSlots() {
        return slots;
    }

    public void addSlot(TimeSlot slot) {
        this.slots.add(slot);
    }
}
