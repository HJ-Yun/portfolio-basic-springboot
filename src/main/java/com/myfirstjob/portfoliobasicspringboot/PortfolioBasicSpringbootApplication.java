package com.myfirstjob.portfoliobasicspringboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class PortfolioBasicSpringbootApplication {

    public static void main(String[] args) {
        SpringApplication.run(PortfolioBasicSpringbootApplication.class, args);
    }

}
