package com.nk.covidcases.config;

import com.nk.covidcases.beans.CovidCases;
import com.nk.covidcases.processor.CovidCasesDataProcessor;
import com.nk.covidcases.repository.CovidCasesRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class SpringBatchConfig {
    @Autowired
    private CovidCasesRepository covidCasesRepository;
    @Autowired
    private JobRepository jobRepository;
    @Autowired
    private PlatformTransactionManager transactionManager;

    @Bean
    public FlatFileItemReader<CovidCases> itemReader() {
        FlatFileItemReader<CovidCases> flatFileItemReader=new FlatFileItemReader<CovidCases>();
        flatFileItemReader.setResource(new FileSystemResource("C:/Users/venka/Downloads/covid_all_countries.csv"));
        flatFileItemReader.setLinesToSkip(1);
        flatFileItemReader.setLineMapper(lineMapper());
        return flatFileItemReader;
    }

    @Bean
    public CovidCasesDataProcessor itemProcessor() {
        return new CovidCasesDataProcessor();
    }

    @Bean
    public RepositoryItemWriter<CovidCases> itemWriter() {
        RepositoryItemWriter<CovidCases> repositoryItemWriter=new RepositoryItemWriter<>();
        repositoryItemWriter.setRepository(covidCasesRepository);
        repositoryItemWriter.setMethodName("save");
        return repositoryItemWriter;
    }

    @Bean
    public LineMapper<CovidCases> lineMapper() {
        DefaultLineMapper<CovidCases> lineMapper = new DefaultLineMapper<>();
        DelimitedLineTokenizer tokenizer=new DelimitedLineTokenizer();
        tokenizer.setDelimiter(",");
        tokenizer.setStrict(false);
        tokenizer.setNames("Countries","Confirmed","Deaths","Recovered","Active");
        BeanWrapperFieldSetMapper<CovidCases> fieldSetMapper=new BeanWrapperFieldSetMapper<>();
        fieldSetMapper.setTargetType(CovidCases.class);
        lineMapper.setLineTokenizer(tokenizer);
        lineMapper.setFieldSetMapper(fieldSetMapper);
        return lineMapper;
    }

    @Bean
    public Step covidCasesStep(JobRepository jobRepository,PlatformTransactionManager transactionManager) {
        return new StepBuilder("covidCasesStep", jobRepository)
                .<CovidCases, CovidCases>chunk(10, transactionManager)
                .reader(itemReader())
                .processor(itemProcessor())
                .writer(itemWriter())
                .build();

    }

    @Bean
    public Job runJob(JobRepository jobRepository){
        return new JobBuilder("covidCasesJob", jobRepository).
                flow(covidCasesStep(jobRepository,transactionManager)).end().build();
    }

}
