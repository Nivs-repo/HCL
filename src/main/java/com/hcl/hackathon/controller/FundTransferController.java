package com.hcl.hackathon.controller;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.hackathon.service.FundTransferService;

@RestController
@RequestMapping("/api/fund-transfer")
public class FundTransferController {

    @Autowired
    private FundTransferService fundTransferService;

    @PostMapping
    public String transferFunds(
            @RequestParam Long customerId,
            @RequestParam String beneficiaryAccountNumber,
            @RequestParam BigDecimal amount,
            @RequestParam String remarks,
            @RequestParam String otp) {

        return fundTransferService.transferFunds(customerId, beneficiaryAccountNumber, amount, remarks, otp);
    }
}
