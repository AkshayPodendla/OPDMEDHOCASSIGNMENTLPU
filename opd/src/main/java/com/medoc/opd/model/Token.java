package com.medoc.opd.model;

import java.time.Instant;
import java.util.UUID;

public class Token implements Comparable<Token> {

    private final String tokenId;
    private final String patientId;
    private final TokenSource source;
    private final Instant createdAt;

    public Token(String patientId, TokenSource source) {
        this.tokenId = UUID.randomUUID().toString();
        this.patientId = patientId;
        this.source = source;
        this.createdAt = Instant.now();
    }

    public String getTokenId() {
        return tokenId;
    }

    public String getPatientId() {
        return patientId;
    }

    public TokenSource getSource() {
        return source;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    @Override
    public int compareTo(Token other) {
        int p = Integer.compare(this.source.getPriority(), other.source.getPriority());
        return (p != 0) ? p : this.createdAt.compareTo(other.createdAt);
    }
}
