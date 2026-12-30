package com.pragma.loanalgorithms;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class LoanAlgorithmsApplication {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(LoanAlgorithmsApplication.class);

    public static void main(String[] args) {
        ConfigurableApplicationContext context =
                SpringApplication.run(LoanAlgorithmsApplication.class, args);

        LOGGER.info(
                "Aplicación {} iniciada correctamente con {} beans registrados.",
                context.getApplicationName(),
                context.getBeanDefinitionCount());
    }
}