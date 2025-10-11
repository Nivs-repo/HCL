package com.hcl.hackathon.dto;

import java.util.List;

public class ResponseDTO {

    private String responseCode;
    private ResponseBody responseBody;

    // Getters and setters
    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public ResponseBody getResponseBody() {
        return responseBody;
    }

    public void setResponseBody(ResponseBody responseBody) {
        this.responseBody = responseBody;
    }

    // Nested class for response body
    public static class ResponseBody {

        private Payload payload;
        private Object errors;  // You can refine this if needed

        // Getters and setters
        public Payload getPayload() {
            return payload;
        }

        public void setPayload(Payload payload) {
            this.payload = payload;
        }

        public Object getErrors() {
            return errors;
        }

        public void setErrors(Object errors) {
            this.errors = errors;
        }
    }

    // Nested class for the payload
    public static class Payload {

        private Long customerId;
        private List<Beneficiary> beneficiaries;

        // Getters and setters
        public Long getCustomerId() {
            return customerId;
        }

        public void setCustomerId(Long customerId) {
            this.customerId = customerId;
        }

        public List<Beneficiary> getBeneficiaries() {
            return beneficiaries;
        }

        public void setBeneficiaries(List<Beneficiary> beneficiaries) {
            this.beneficiaries = beneficiaries;
        }
    }

    // Nested class for individual beneficiaries
    public static class Beneficiary {

        private Long beneficiaryId;
        private String beneficiaryName;
        private String beneficiaryAccountNumber;
        private String accountType;
        private String createdAt;

        // Getters and setters
        public Long getBeneficiaryId() {
            return beneficiaryId;
        }

        public void setBeneficiaryId(Long beneficiaryId) {
            this.beneficiaryId = beneficiaryId;
        }

        public String getBeneficiaryName() {
            return beneficiaryName;
        }

        public void setBeneficiaryName(String beneficiaryName) {
            this.beneficiaryName = beneficiaryName;
        }

        public String getBeneficiaryAccountNumber() {
            return beneficiaryAccountNumber;
        }

        public void setBeneficiaryAccountNumber(String beneficiaryAccountNumber) {
            this.beneficiaryAccountNumber = beneficiaryAccountNumber;
        }

        public String getAccountType() {
            return accountType;
        }

        public void setAccountType(String accountType) {
            this.accountType = accountType;
        }

        public String getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
        }
    }
}
