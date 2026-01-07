package com.avinash.linkedIn.common_module.audit;


import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AuditorAwareImpl implements AuditorAware<Long> {

    @Override
    public Optional<Long> getCurrentAuditor() {
        // TEMP: replace with JWT / SecurityContext later
        return Optional.of(1L);
    }
}
