package com.hcl.hackathon.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
public class ApiResponse<T> {
    private String responseCode;
    private ResponseBody<T> responseBody;

    @Data
    @NoArgsConstructor
    public static class ResponseBody<T> {
        private T payload;
        private List<ErrorDetail> errors;
    }

    @Data
    @AllArgsConstructor
    public static class ErrorDetail {
        private String code;
        private String description;
    }
}
