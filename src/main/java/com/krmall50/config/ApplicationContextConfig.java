package com.krmall50.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@ComponentScan(basePackages = "com.krmall50")
@EnableTransactionManagement
@EnableAspectJAutoProxy
public class ApplicationContextConfig {
}
