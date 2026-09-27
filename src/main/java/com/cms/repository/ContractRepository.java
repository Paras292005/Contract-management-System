package com.cms.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cms.entity.Contract;

public interface ContractRepository extends JpaRepository<Contract, Long> {

    List<Contract> findByTitleContainingIgnoreCase(String title);

    List<Contract> findByPartyNameContainingIgnoreCase(String partyName);

    List<Contract> findByStatusIgnoreCase(String status);
    
    List<Contract> findByEndDateBetween(LocalDate startDate, LocalDate endDate);

    long countByStatusIgnoreCase(String status);
}