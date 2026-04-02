package com.pravallika.inventory.controller;

import com.pravallika.inventory.dto.ApiResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.batch.core.*;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/batch")
public class BatchController {


    private final JobLauncher jobLauncher;
    private final Job productJob;

    @PostMapping("/import-products")
    public ResponseEntity<ApiResponse<String>> runProductBatch() throws Exception {

        JobParameters params = new JobParametersBuilder()
                .addLong("time", System.currentTimeMillis())  // new run every time
                .toJobParameters();

        jobLauncher.run(productJob, params);

        return ResponseEntity.ok(
                ApiResponse.success("Product CSV Import Job Started", "Batch Running")
        );
    }
}
