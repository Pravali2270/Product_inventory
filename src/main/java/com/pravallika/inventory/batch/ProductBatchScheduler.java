package com.pravallika.inventory.batch;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class ProductBatchScheduler {

    private final JobLauncher jobLauncher;
    private final Job productJob;

    // Run batch daily at 1 AM
    @Scheduled(cron = "0 0 1 * * ?")
    public void runBatchJob() throws Exception {
        log.warn("Running Product Batch Job...");

        JobParameters params = new JobParametersBuilder()
                .addLong("time", System.currentTimeMillis())
                .toJobParameters();

        jobLauncher.run(productJob, params);

        log.warn("Product Batch Job Completed.");
    }
}
