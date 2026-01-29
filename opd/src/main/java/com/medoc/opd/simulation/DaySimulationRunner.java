package com.medoc.opd.simulation;

import com.medoc.opd.model.Doctor;
import com.medoc.opd.model.TimeSlot;
import com.medoc.opd.model.TokenSource;
import com.medoc.opd.service.TokenAllocationService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.List;

@Component
public class DaySimulationRunner implements CommandLineRunner {

    private final TokenAllocationService allocationService;

    public DaySimulationRunner(TokenAllocationService allocationService) {
        this.allocationService = allocationService;
    }

    @Override
    public void run(String... args) {

        System.out.println("\n=== OPD DAY SIMULATION (3 DOCTORS) START ===");

        Doctor d1 = createDoctor("D1", "Dr. A", "S1");
        Doctor d2 = createDoctor("D2", "Dr. B", "S2");
        Doctor d3 = createDoctor("D3", "Dr. C", "S3");

        List<Doctor> doctors = List.of(d1, d2, d3);

        for (Doctor doctor : doctors) {
            System.out.println("\n--- Allocating for " + doctor.getName() + " ---");
            TimeSlot slot = doctor.getSlots().get(0);

            allocate("P1", TokenSource.WALK_IN, slot);
            allocate("P2", TokenSource.ONLINE_BOOKING, slot);
            allocate("P3", TokenSource.FOLLOW_UP, slot);
            allocate("P4", TokenSource.WALK_IN, slot);

            System.out.println("Emergency arrives for " + doctor.getName());
            allocate("P5", TokenSource.EMERGENCY, slot);

            System.out.println("Final status for " + doctor.getName());
            System.out.println("Active tokens   : " + slot.getActiveTokens().size());
            System.out.println("Waitlist tokens : " + slot.getWaitlist().size());
        }

        System.out.println("\n=== OPD DAY SIMULATION END ===");
    }

    private Doctor createDoctor(String id, String name, String slotId) {
        Doctor doctor = new Doctor(id, name);
        TimeSlot slot = new TimeSlot(
                slotId,
                LocalTime.of(10, 0),
                LocalTime.of(11, 0),
                3
        );
        doctor.addSlot(slot);
        return doctor;
    }

    private void allocate(String patientId, TokenSource source, TimeSlot slot) {
        var result = allocationService.allocateToken(slot, patientId, source);
        System.out.println(
                "Patient " + patientId + " (" + source + ") → " + result
        );
    }
}
