package com.avinash.linkedIn.common_module.annotations;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@ComponentScan(basePackages = {
        "com.avinash.linkedIn.common_module",
        "com.avinash.linkedIn.service_module"
})
@EnableJpaRepositories("com.avinash.linkedIn.service_module.repository")
@EntityScan("com.avinash.linkedIn.service_module.entity")
public @interface EnableLinkedInApp {
}

