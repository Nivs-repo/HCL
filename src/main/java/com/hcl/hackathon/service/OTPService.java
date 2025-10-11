package com.hcl.hackathon.service;

import org.springframework.stereotype.Service;

@Service
public class OTPService {
    // Assume this is an external service that validates OTP
    public boolean validateOtp(String email, String otp) {
        // Logic to call third-party API and validate OTP
        // Return true if valid, false otherwise
        return true; // For the sake of simplicity, assume it always returns true
    }
}
