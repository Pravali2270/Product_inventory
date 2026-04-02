package com.pravallika.inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {
    private String status;
    private String message;
    private T data;
    private LocalDateTime timeStamp;

    public static <T> ApiResponse<T> success(String message,T data){
        return new ApiResponse<>(
                "SUCCESS",
                message,
                data,
                LocalDateTime.now());
    }

    public static <T> ApiResponse<T> error(String message){
        return new ApiResponse<>(
                "ERROR",
                message,
                null,
                LocalDateTime.now());
    }
}
