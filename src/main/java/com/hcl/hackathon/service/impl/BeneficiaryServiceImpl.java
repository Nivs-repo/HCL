package com.hcl.hackathon.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.hcl.hackathon.dto.BeneficiaryDTO;
import com.hcl.hackathon.entity.Beneficiary;
import com.hcl.hackathon.entity.Customer;
import com.hcl.hackathon.exception.BusinessException;
import com.hcl.hackathon.repository.BeneficiaryRepository;
import com.hcl.hackathon.repository.CustomerRepository;
import com.hcl.hackathon.service.BeneficiaryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BeneficiaryServiceImpl implements BeneficiaryService {

    private final BeneficiaryRepository beneficiaryRepository;
    
    private final CustomerRepository customerRepository;

    @Override
    public List<Beneficiary> getBeneficiariesByCustomerId(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new BusinessException("404", "Customer not found"));

        return beneficiaryRepository.findByCustomer_customerId(customerId);
    }

    private BeneficiaryDTO convertToDto(Beneficiary b) {
        BeneficiaryDTO dto = new BeneficiaryDTO();
        dto.setBeneficiaryId(b.getBeneficiaryId());
        dto.setBeneficiaryName(b.getBeneficiaryName());
        dto.setBeneficiaryAccountNumber(b.getBeneficiaryAccountNumber());
        dto.setAccountType(b.getAccountType().name());
        dto.setCreatedAt(b.getCreatedAt());
        return dto;
    }

}
