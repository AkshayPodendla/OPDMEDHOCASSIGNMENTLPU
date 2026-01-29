package com.medoc.opd.service;

import com.medoc.opd.model.TimeSlot;
import com.medoc.opd.model.Token;
import com.medoc.opd.model.TokenSource;
import org.springframework.stereotype.Service;

@Service
public class TokenAllocationService {

    public AllocationResult allocateToken(
            TimeSlot slot,
            String patientId,
            TokenSource source
    ) {
        Token newToken = new Token(patientId, source);
        System.out.println("Created tokenId = " + newToken.getTokenId());


        synchronized (slot) {

            // Case 1: Slot has free space
            if (slot.getActiveTokens().size() < slot.getMaxCapacity()) {
                slot.getActiveTokens().add(newToken);
                return AllocationResult.ALLOCATED;
            }

            // Case 2: Slot is full → compare priority
            Token lowestPriorityToken = slot.getActiveTokens().peek();

            if (lowestPriorityToken != null &&
                    newToken.compareTo(lowestPriorityToken) < 0) {

                // Remove LOWEST priority token
                slot.getActiveTokens().poll();
                slot.getWaitlist().add(lowestPriorityToken);

                // Add higher priority token
                slot.getActiveTokens().add(newToken);
                return AllocationResult.REALLOCATED;
            }

            // Case 3: No space → waitlist
            slot.getWaitlist().add(newToken);
            return AllocationResult.WAITLISTED;
        }

    }
    public boolean cancelToken(TimeSlot slot, String tokenId) {

        synchronized (slot) {

            // Try removing from active tokens
            Token removed = slot.getActiveTokens()
                    .stream()
                    .filter(t -> t.getTokenId().equals(tokenId))
                    .findFirst()
                    .orElse(null);

            if (removed != null) {
                slot.getActiveTokens().remove(removed);

                // Promote from waitlist if available
                if (!slot.getWaitlist().isEmpty()) {
                    Token next = slot.getWaitlist().poll();
                    slot.getActiveTokens().add(next);
                }
                return true;
            }

            // Try removing from waitlist
            boolean removedFromWaitlist =
                    slot.getWaitlist().removeIf(t -> t.getTokenId().equals(tokenId));

            return removedFromWaitlist;
        }
    }

}
