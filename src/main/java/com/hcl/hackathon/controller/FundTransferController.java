package com.hcl.hackathon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.hackathon.dto.FundTransferRequest;
import com.hcl.hackathon.service.FundTransferService;

@RestController
@RequestMapping("/api/fund-transfer")
public class FundTransferController {

    @Autowired
    private FundTransferService fundTransferService;

    @PostMapping
    public String transferFunds(@RequestBody FundTransferRequest fundTransferRequest) {
        // You can now access all the fields from fundTransferRequest.
        return fundTransferService.transferFunds(fundTransferRequest);
    }
}
