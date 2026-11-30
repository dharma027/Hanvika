package com.hanvika;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.ImportResource;

/** Spring Boot entry point. Legacy MVC beans remain configured in applicationContext.xml. */
@SpringBootConfiguration
@EnableAutoConfiguration
@ImportResource("classpath:applicationContext.xml")
public class HanvikaServerApplication extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(HanvikaServerApplication.class, args);
    }

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(HanvikaServerApplication.class);
    }
}
