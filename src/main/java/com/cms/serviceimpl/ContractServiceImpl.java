package com.cms.serviceimpl;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.cms.dto.ContractAnalyticsResponse;
import com.cms.dto.ContractRequest;
import com.cms.dto.ContractResponse;
import com.cms.entity.Contract;
import com.cms.exception.ResourceNotFoundException;
import com.cms.repository.ContractRepository;
import com.cms.service.ContractService;



@Service
public class ContractServiceImpl implements ContractService {

    private final ContractRepository contractRepository;

    public ContractServiceImpl(ContractRepository contractRepository) {
        this.contractRepository = contractRepository;
    }

    @Override
    public ContractResponse createContract(ContractRequest request) {

        Contract contract = new Contract();

        contract.setTitle(request.getTitle());
        contract.setPartyName(request.getPartyName());
        contract.setStatus(request.getStatus());
        contract.setStartDate(request.getStartDate());
        contract.setEndDate(request.getEndDate());

        Contract savedContract = contractRepository.save(contract);

        return mapToResponse(savedContract);
    }

    @Override
    public List<ContractResponse> getAllContracts() {

        List<Contract> contracts = contractRepository.findAll();

        contracts.forEach(this::updateExpiredStatus);

        return contracts.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ContractResponse getContractById(Long id) {

        Contract contract = contractRepository.findById(id)
        		.orElseThrow(() -> new ResourceNotFoundException(
        		        "Contract not found with id: " + id));
        
        updateExpiredStatus(contract);

        return mapToResponse(contract);
    }
    private void updateExpiredStatus(Contract contract) {

        if (contract.getEndDate() != null
                && contract.getEndDate().isBefore(LocalDate.now())
                && !"Expired".equalsIgnoreCase(contract.getStatus())) {

            contract.setStatus("Expired");
            contractRepository.save(contract);
        }
    }

	@Override
    public ContractResponse updateContract(Long id, ContractRequest request) {

        Contract contract = contractRepository.findById(id)
        		.orElseThrow(() -> new ResourceNotFoundException(
        		        "Contract not found with id: " + id));
        contract.setTitle(request.getTitle());
        contract.setPartyName(request.getPartyName());
        contract.setStatus(request.getStatus());
        contract.setStartDate(request.getStartDate());
        contract.setEndDate(request.getEndDate());

        Contract updatedContract = contractRepository.save(contract);

        return mapToResponse(updatedContract);
    }

    @Override
    public void deleteContract(Long id) {

        Contract contract = contractRepository.findById(id)
        		.orElseThrow(() -> new ResourceNotFoundException(
        		        "Contract not found with id: " + id));
        contractRepository.delete(contract);
    }

    private ContractResponse mapToResponse(Contract contract) {

        return new ContractResponse(
                contract.getId(),
                contract.getTitle(),
                contract.getPartyName(),
                contract.getStatus(),
                contract.getStartDate(),
                contract.getEndDate()
        );
    }

    @Override
    public List<ContractResponse> searchByTitle(String title) {

        return contractRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ContractResponse> searchByPartyName(String partyName) {

        return contractRepository.findByPartyNameContainingIgnoreCase(partyName)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ContractResponse> searchByStatus(String status) {

        return contractRepository.findByStatusIgnoreCase(status)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Page<ContractResponse> getAllContracts(Pageable pageable) {

        return contractRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    @Override
    public List<ContractResponse> getUpcomingExpiringContracts(int days) {

        LocalDate today = LocalDate.now();
        LocalDate futureDate = today.plusDays(days);

        return contractRepository
                .findByEndDateBetween(today, futureDate)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ContractAnalyticsResponse getContractAnalytics() {
    	
    	List<Contract> contracts = contractRepository.findAll();

    	contracts.forEach(this::updateExpiredStatus);
    	
    	long totalContracts = contractRepository.count();

    	long runningContracts =
    	        contractRepository.countByStatusIgnoreCase("Running");

    	long signedContracts =
    	        contractRepository.countByStatusIgnoreCase("Signed");

    	long expiredContracts =
    	        contractRepository.countByStatusIgnoreCase("Expired");

        LocalDate today = LocalDate.now();
        LocalDate thirtyDaysLater = today.plusDays(30);

        long expiringSoonContracts =
                contractRepository
                        .findByEndDateBetween(today, thirtyDaysLater)
                        .size();

        return new ContractAnalyticsResponse(
                totalContracts,
                runningContracts,
                signedContracts,
                expiredContracts,
                expiringSoonContracts
        );
    }
}