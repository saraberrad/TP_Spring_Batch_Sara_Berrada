package ma.formation.batch.springbatchtp.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BatchConfig {
    @Bean
    public Job clientJob(JobRepository jobRepository,
                         @Qualifier("importClienStep") Step importClienStep,
                         @Qualifier("statisticsStep") Step statisticsStep,
                         @Qualifier("pdfReportStep") Step pdfReportStep) {
        return new JobBuilder("clientJob", jobRepository)
                .start(importClienStep)
                .next(statisticsStep)
                .next(pdfReportStep)
                .build();
    }
}
