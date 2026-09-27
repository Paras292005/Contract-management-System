package com.cms.service;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.cms.dto.ContractAnalyticsResponse;
import com.cms.dto.ContractRequest;
import com.cms.dto.ContractResponse;

public interface ContractService {

    ContractResponse createContract(ContractRequest request);

    List<ContractResponse> getAllContracts();

    Page<ContractResponse> getAllContracts(Pageable pageable);

    ContractResponse getContractById(Long id);

    ContractResponse updateContract(Long id, ContractRequest request);

    void deleteContract(Long id);

    List<ContractResponse> searchByTitle(String title);

    List<ContractResponse> searchByPartyName(String partyName);

    List<ContractResponse> searchByStatus(String status);
    
    List<ContractResponse> getUpcomingExpiringContracts(int days);
    
    ContractAnalyticsResponse getContractAnalytics();
}