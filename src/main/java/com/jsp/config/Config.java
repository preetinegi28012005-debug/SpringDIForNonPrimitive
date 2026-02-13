package com.jsp.config;

import org.springframework.context.annotation.*;


@Configuration
@ComponentScan(basePackages = {"com.jsp"})
@PropertySource(value = "app.properties")

public class Config {


}
