package com.company.nameapi.model;

public class NameResponse {
    private String legalName;

    public NameResponse() {}

    public NameResponse(String legalName) {
        this.legalName = legalName;
    }

    public String getLegalName() { return legalName; }
    public void setLegalName(String legalName) { this.legalName = legalName; }
}
