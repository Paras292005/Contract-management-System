package com.cms.dto;

import java.time.LocalDate;

public class ContractResponse {

    private Long id;
    private String title;
    private String partyName;
    private String status;
    private LocalDate startDate;
    private LocalDate endDate;

    public ContractResponse() {
    }

    public ContractResponse(Long id, String title, String partyName,
                            String status, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.title = title;
        this.partyName = partyName;
        this.status = status;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPartyName() {
        return partyName;
    }

    public void setPartyName(String partyName) {
        this.partyName = partyName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}