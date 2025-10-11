package com.hcl.hackathon.service.impl;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcl.hackathon.dto.FundTransferRequest;
import com.hcl.hackathon.entity.Account;
import com.hcl.hackathon.entity.Beneficiary;
import com.hcl.hackathon.entity.Customer;
import com.hcl.hackathon.entity.Transac;
import com.hcl.hackathon.repository.AccountRepository;
import com.hcl.hackathon.repository.BeneficiaryRepository;
import com.hcl.hackathon.repository.CustomerRepository;
import com.hcl.hackathon.repository.TransactionRepository;
import com.hcl.hackathon.service.FundTransferService;
import com.hcl.hackathon.service.OTPService;

@Service
public class FundTransferServiceImpl implements FundTransferService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private BeneficiaryRepository beneficiaryRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private OTPService otpService; // Hypothetical service for OTP validation

    @Override
    public String transferFunds(FundTransferRequest fundTransferRequest) {
        // Validate customer
        Optional<Customer> customerOpt = customerRepository.findById(fundTransferRequest.getCustomerId());
        if (customerOpt.isEmpty()) {
            return "Customer not found.";
        }

        Customer customer = customerOpt.get();

        // Validate beneficiary
        Optional<Beneficiary> beneficiaryOpt = beneficiaryRepository.findByBeneficiaryAccountNumber(fundTransferRequest.getBeneficiaryAccountNumber());
        if (beneficiaryOpt.isEmpty()) {
            return "Beneficiary not found.";
        }

        Beneficiary beneficiary = beneficiaryOpt.get();

        // Validate customer account
        Optional<Account> customerAccountOpt = accountRepository.findByAccountNumber(customer.getEmail());
        if (customerAccountOpt.isEmpty()) {
            return "Customer account not found.";
        }

        Account customerAccount = customerAccountOpt.get();

        // Check if sufficient balance
        if (customerAccount.getAvailableBalance().compareTo(fundTransferRequest.getAmount()) < 0) {
            return "Insufficient balance.";
        }

        // Validate OTP using third-party service
        boolean isOtpValid = otpService.validateOtp(customer.getEmail(), fundTransferRequest.getOtp()); // You would call the third-party API here.
        if (!isOtpValid) {
            return "Invalid OTP.";
        }

        // Process the Transac (Debit the customer account and Credit the beneficiary account)
        // Debit the customer account
        customerAccount.setAvailableBalance(customerAccount.getAvailableBalance().subtract(fundTransferRequest.getAmount()));
        accountRepository.save(customerAccount);

        // Credit the beneficiary account (Assume beneficiary has an account)
        Optional<Account> beneficiaryAccountOpt = accountRepository.findByAccountNumber(fundTransferRequest.getBeneficiaryAccountNumber());
        if (beneficiaryAccountOpt.isEmpty()) {
            return "Beneficiary's account not found.";
        }
        Account beneficiaryAccount = beneficiaryAccountOpt.get();
        beneficiaryAccount.setAvailableBalance(beneficiaryAccount.getAvailableBalance().add(fundTransferRequest.getAmount()));
        accountRepository.save(beneficiaryAccount);

        // Create the Transac records
        Transac customerTransaction = new Transac(customerAccount.getAccountId(), fundTransferRequest.getAmount(), fundTransferRequest.getRemarks(), "DR");
        transactionRepository.save(customerTransaction);

        Transac beneficiaryTransaction = new Transac(beneficiaryAccount.getAccountId(), fundTransferRequest.getAmount(), fundTransferRequest.getRemarks(), "CR");
        transactionRepository.save(beneficiaryTransaction);

        return "Transfer successful.";
    }
}
