package com.empresa.solicitudes.config;

import com.empresa.solicitudes.entity.Solicitud;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.database.JpaPagingItemReader;
import org.springframework.batch.item.database.builder.JpaPagingItemReaderBuilder;
import org.springframework.batch.item.support.builder.CompositeItemWriterBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import java.time.LocalDate;

@Configuration
@EnableBatchProcessing
public class BatchConfig {

    @Bean
    public JpaPagingItemReader<Solicitud> solicitudesAntiguasReader(EntityManagerFactory emf) {
        return new JpaPagingItemReaderBuilder<Solicitud>()
                .name("solicitudesAntiguasReader")
                .entityManagerFactory(emf)
                .queryString("SELECT s FROM Solicitud s WHERE s.fechaCreacion < :fechaLimite")
                .parameterValues(java.util.Map.of("fechaLimite", LocalDate.now().minusDays(30)))
                .pageSize(50)
                .build();
    }

    @Bean
    public Step procesarSolicitudesAntiguasStep(JobRepository jobRepository,
                                                PlatformTransactionManager transactionManager,
                                                JpaPagingItemReader<Solicitud> reader) {
        return new StepBuilder("procesarSolicitudesAntiguasStep", jobRepository)
                .<Solicitud, Solicitud>chunk(50, transactionManager)
                .reader(reader)
                .processor(item -> {
                    item.setEstado("Cerrado");
                    return item;
                })
                .writer(new CompositeItemWriterBuilder<Solicitud>()
                        .delegates(java.util.List.of(items -> {}))
                        .build())
                .build();
    }

    @Bean
    public Job procesarSolicitudesAntiguasJob(JobRepository jobRepository,
                                              Step procesarSolicitudesAntiguasStep) {
        return new JobBuilder("procesarSolicitudesAntiguasJob", jobRepository)
                .start(procesarSolicitudesAntiguasStep)
                .build();
    }
}
