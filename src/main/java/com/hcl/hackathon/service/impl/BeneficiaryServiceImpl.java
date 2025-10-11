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
    public List<BeneficiaryDTO> getBeneficiariesByCustomerId(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new BusinessException("Customer not found", "Customer not found"));

        return customer.getBeneficiaries().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private BeneficiaryDTO convertToDto(Beneficiary b) {
        BeneficiaryDTO dto = new BeneficiaryDTO();
        dto.setBeneficiaryId(b.getId());
        dto.setBeneficiaryName(b.getBeneficiaryName());
        dto.setBeneficiaryAccountNumber(b.getBeneficiaryAccountNumber());
        dto.setAccountType(b.getAccountType());
        dto.setCreatedAt(b.getCreatedAt());
        return dto;
    }

}
