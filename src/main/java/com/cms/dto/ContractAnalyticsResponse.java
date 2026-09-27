package com.cms.dto;

public class ContractAnalyticsResponse {

    private long totalContracts;
    private long runningContracts;
    private long signedContracts;
    private long expiredContracts;
    private long expiringSoonContracts;

    public ContractAnalyticsResponse() {
    }

    public ContractAnalyticsResponse(long totalContracts,
                                     long runningContracts,
                                     long signedContracts,
                                     long expiredContracts,
                                     long expiringSoonContracts) {

        this.totalContracts = totalContracts;
        this.runningContracts = runningContracts;
        this.signedContracts = signedContracts;
        this.expiredContracts = expiredContracts;
        this.expiringSoonContracts = expiringSoonContracts;
    }

    public long getTotalContracts() {
        return totalContracts;
    }

    public void setTotalContracts(long totalContracts) {
        this.totalContracts = totalContracts;
    }

    public long getRunningContracts() {
        return runningContracts;
    }

    public void setRunningContracts(long runningContracts) {
        this.runningContracts = runningContracts;
    }

    public long getSignedContracts() {
        return signedContracts;
    }

    public void setSignedContracts(long signedContracts) {
        this.signedContracts = signedContracts;
    }

    public long getExpiredContracts() {
        return expiredContracts;
    }

    public void setExpiredContracts(long expiredContracts) {
        this.expiredContracts = expiredContracts;
    }

    public long getExpiringSoonContracts() {
        return expiringSoonContracts;
    }

    public void setExpiringSoonContracts(long expiringSoonContracts) {
        this.expiringSoonContracts = expiringSoonContracts;
    }
}