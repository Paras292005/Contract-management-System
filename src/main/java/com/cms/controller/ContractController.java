package com.cms.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;

import com.cms.dto.ContractAnalyticsResponse;
import com.cms.dto.ContractRequest;
import com.cms.dto.ContractResponse;
import com.cms.service.ContractService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/contracts")
public class ContractController {

    private final ContractService contractService;

    public ContractController(ContractService contractService) {
        this.contractService = contractService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<ContractResponse> createContract(
            @Valid @RequestBody ContractRequest request) {

        ContractResponse response = contractService.createContract(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<ContractResponse>> getAllContracts() {

        List<ContractResponse> contracts = contractService.getAllContracts();

        return ResponseEntity.ok(contracts);
    }
    
    @GetMapping("/search/title")
    public ResponseEntity<List<ContractResponse>> searchByTitle(
            @RequestParam String title) {

        return ResponseEntity.ok(
                contractService.searchByTitle(title)
        );
    }
    
    @GetMapping("/search/party")
    public ResponseEntity<List<ContractResponse>> searchByPartyName(
            @RequestParam String partyName) {

        return ResponseEntity.ok(
                contractService.searchByPartyName(partyName)
        );
    }
    
    @GetMapping("/search/status")
    public ResponseEntity<List<ContractResponse>> searchByStatus(
            @RequestParam String status) {

        return ResponseEntity.ok(
                contractService.searchByStatus(status)
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ContractResponse> getContractById(
            @PathVariable Long id) {

        ContractResponse response = contractService.getContractById(id);

        return ResponseEntity.ok(response);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ContractResponse> updateContract(
            @PathVariable Long id,
            @Valid @RequestBody ContractRequest request) {

        ContractResponse response =
                contractService.updateContract(id, request);

        return ResponseEntity.ok(response);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteContract(
            @PathVariable Long id) {

        contractService.deleteContract(id);

        return ResponseEntity.ok("Contract deleted successfully");
    }

    @GetMapping("/page")
    public ResponseEntity<Page<ContractResponse>> getContractsWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return ResponseEntity.ok(
                contractService.getAllContracts(pageable)
        );
    }
    
    @GetMapping("/expiring")
    public ResponseEntity<List<ContractResponse>> getUpcomingExpiringContracts(
            @RequestParam(defaultValue = "30") int days) {

        return ResponseEntity.ok(
                contractService.getUpcomingExpiringContracts(days)
        );
    }
    
    @GetMapping("/analytics")
    public ResponseEntity<ContractAnalyticsResponse> getContractAnalytics() {

        return ResponseEntity.ok(
                contractService.getContractAnalytics()
        );
    }
}