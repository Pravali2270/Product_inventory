package com.pravallika.inventory.batch;

import com.pravallika.inventory.dto.ProductCsvDTO;
import com.pravallika.inventory.entity.Product;
import com.pravallika.inventory.repository.CategoryRepository;
import com.pravallika.inventory.repository.ProductRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.*;
import org.springframework.batch.core.configuration.annotation.*;
import org.springframework.batch.core.job.builder.JobBuilder;

import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.file.*;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@RequiredArgsConstructor
public class ProductBatchConfig {

    private final ProductRepository productRepo;

    @Bean
    public FlatFileItemReader<ProductCsvDTO> productReader() {
        return new FlatFileItemReaderBuilder<ProductCsvDTO>()
                .name("productCsvReader")
                .resource(new ClassPathResource("batch/products.csv"))
                .delimited()
                .names("name", "description", "price", "categoryId")
                .fieldSetMapper(new BeanWrapperFieldSetMapper<>() {{
                    setTargetType(ProductCsvDTO.class);
                }})
                .build();
    }

    @Bean
    public ProductItemProcessor productProcessor(CategoryRepository categoryRepo) {
        return new ProductItemProcessor(categoryRepo);
    }

    @Bean
    public RepositoryItemWriter<Product> productWriter() {
        RepositoryItemWriter<Product> writer = new RepositoryItemWriter<>();
        writer.setRepository(productRepo);
        writer.setMethodName("save");
        return writer;
    }

    @Bean
    public Step productStep(JobRepository jobRepository,
                            PlatformTransactionManager transactionManager,
                            ProductItemProcessor productProcessor) {
        return new StepBuilder("productStep", jobRepository)
                .<ProductCsvDTO, Product>chunk(10, transactionManager)
                .reader(productReader())
                .processor(productProcessor)
                .writer(productWriter())
                .build();
    }

    @Bean
    public Job productJob(JobRepository jobRepository,
                          PlatformTransactionManager transactionManager,
                          Step productStep) {

        return new JobBuilder("productJob", jobRepository)
                .start(productStep)
                .build();
    }
}
