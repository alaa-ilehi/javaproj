package com.eventhub.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@ComponentScan("com.eventhub")
@EnableTransactionManagement
@Import({WebMvcConfig.class, HibernateConfig.class})
public class AppConfig {
}
