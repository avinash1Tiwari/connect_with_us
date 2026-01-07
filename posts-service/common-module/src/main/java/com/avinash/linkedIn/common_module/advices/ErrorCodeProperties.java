package com.avinash.linkedIn.common_module.advices;

import jakarta.annotation.PostConstruct;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.Map;

@Data
@Component
@ConfigurationProperties(prefix = "error-codes")
public class ErrorCodeProperties {

    private Map<String, ErrorCodeConfig> codes;

    public Map<String, ErrorCodeConfig> getCodes() {
        return codes;
    }

    public void setCodes(Map<String, ErrorCodeConfig> codes) {
        this.codes = codes;
    }

    @PostConstruct
    public void debug() {
        System.out.println("Loaded error codes: " + codes);
    }

}

