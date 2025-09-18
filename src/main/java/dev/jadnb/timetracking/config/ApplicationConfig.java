package dev.jadnb.timetracking.config;

import dev.jadnb.timetracking.domain.UUIDGenerator;
import dev.jadnb.timetracking.domain.time.TimeProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.UUID;

@Configuration
public class ApplicationConfig {

    @Bean
    public TimeProvider currentSystemTimeProvider() {
        return System::currentTimeMillis;
    }

    @Bean
    public UUIDGenerator uuidGenerator() {
        return UUID::randomUUID;
    }

}
