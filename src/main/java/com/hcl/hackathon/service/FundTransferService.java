package com.hcl.hackathon.service;

import java.math.BigDecimal;

import com.hcl.hackathon.dto.FundTransferRequest;

public interface FundTransferService {
    String transferFunds(FundTransferRequest fundTransferRequest);
}
