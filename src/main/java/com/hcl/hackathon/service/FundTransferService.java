package com.hcl.hackathon.service;

import java.math.BigDecimal;

public interface FundTransferService {
    String transferFunds(Long customerId, String beneficiaryAccountNumber, BigDecimal amount, String remarks, String otp);
}
