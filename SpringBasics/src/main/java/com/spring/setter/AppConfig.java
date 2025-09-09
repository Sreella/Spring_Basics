package com.spring.setter;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = {"com.spring.setter", "com.spring.constructor"})
@PropertySource("classpath:application.properties")
public class AppConfig {

}
