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
 public class ApiError {
        private String status;
        private String message;
        private LocalDateTime timestamp;
        private String path;

    }
