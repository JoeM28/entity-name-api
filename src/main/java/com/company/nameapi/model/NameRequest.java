package com.company.nameapi.model;

public class NameRequest {
    private String legalName;

    public NameRequest() {}

    public NameRequest(String legalName) {
        this.legalName = legalName;
    }

    public String getLegalName() { return legalName; }
    public void setLegalName(String legalName) { this.legalName = legalName; }
}
