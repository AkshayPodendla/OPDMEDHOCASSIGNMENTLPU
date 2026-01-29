package com.medoc.opd.controller;

import com.medoc.opd.model.TokenSource;

public class CreateTokenRequest {

    private String patientId;
    private TokenSource source;

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public TokenSource getSource() {
        return source;
    }

    public void setSource(TokenSource source) {
        this.source = source;
    }
}
