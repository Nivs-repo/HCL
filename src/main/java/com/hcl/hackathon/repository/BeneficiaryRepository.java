package com.hcl.hackathon.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hcl.hackathon.entity.Beneficiary;

@Repository
public interface BeneficiaryRepository extends JpaRepository<Beneficiary, Long> {

	List<Beneficiary> findByCustomer_customerId(Long customerId);
    
    Optional<Beneficiary> findByBeneficiaryAccountNumber(String accountNumber);
    


}
