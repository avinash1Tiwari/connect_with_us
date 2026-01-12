package com.avinash.linkedIn.service_module;

import com.avinash.linkedIn.common_module.annotations.EnableLinkedInApp;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableLinkedInApp
@EnableJpaAuditing
@SpringBootApplication
@EnableDiscoveryClient
public class PostServiceApplication {
    public static void main(String[] args) {
        org.springframework.boot.SpringApplication.run(PostServiceApplication.class, args);
    }
}
