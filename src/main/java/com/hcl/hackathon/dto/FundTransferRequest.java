package com.hcl.hackathon.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class FundTransferRequest {

    private Long customerId;
    private String beneficiaryAccountNumber;
    private BigDecimal amount;
    private String remarks;
    private String otp;

 
}
