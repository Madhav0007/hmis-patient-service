package com.example1.project.config;

import io.sentry.Sentry;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;


@Configuration
public class SentryConfig {
    @Value("${sentry.dsn}")
    private String dsnUrl;

    @Value("${sentry.traces-sample-rate}")
    private Double tracesSampleRate;

    @Value("${spring.application.name}")
    private String releaseName;

    @PostConstruct
    public void initSentry() {
        Sentry.init(options -> {
            options.setDsn(dsnUrl);
            options.setTracesSampleRate(tracesSampleRate);
            options.setRelease(releaseName);
        });
    }
}
