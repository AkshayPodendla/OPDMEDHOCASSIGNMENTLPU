package com.medoc.opd.controller;

import com.medoc.opd.model.TimeSlot;
import com.medoc.opd.model.TokenSource;
import com.medoc.opd.service.AllocationResult;
import com.medoc.opd.service.TokenAllocationService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;

@RestController
@RequestMapping("/token")
public class TokenController {

    private final TokenAllocationService allocationService;

    // Simple in-memory slot (for assignment)
    private final TimeSlot demoSlot =
            new TimeSlot("S1", LocalTime.of(10, 0),
                    LocalTime.of(11, 0), 3);

    public TokenController(TokenAllocationService allocationService) {
        this.allocationService = allocationService;
    }

    @PostMapping
    public String createToken(@RequestBody CreateTokenRequest request) {

        AllocationResult result = allocationService.allocateToken(
                demoSlot,
                request.getPatientId(),
                request.getSource()
        );

        return "Result: " + result;
    }

    @GetMapping("/status")
    public String slotStatus() {
        return "Active: " + demoSlot.getActiveTokens().size()
                + ", Waitlist: " + demoSlot.getWaitlist().size();
    }
    @DeleteMapping("/{tokenId}")
    public String cancelToken(@PathVariable String tokenId) {

        boolean cancelled = allocationService.cancelToken(demoSlot, tokenId);

        return cancelled
                ? "Token cancelled successfully"
                : "Token not found";
    }

}
