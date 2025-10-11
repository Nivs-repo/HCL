package com.hcl.hackathon.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.hackathon.dto.BeneficiaryDTO;
import com.hcl.hackathon.entity.Beneficiary;
import com.hcl.hackathon.service.BeneficiaryService;
import com.hcl.hackathon.util.ResponseBuilder;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryController {

    private final BeneficiaryService beneficiaryService;

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<?> getBeneficiariesByCustomerId(@PathVariable Long customerId) {
    	List<BeneficiaryDTO> beneficiaries = beneficiaryService.getBeneficiariesByCustomerId(customerId);

        var responseBody = new java.util.HashMap<String, Object>();
        responseBody.put("customerId", customerId);
        responseBody.put("beneficiaries", beneficiaries);

        return ResponseBuilder.buildSuccessResponse(responseBody);
    }
}
