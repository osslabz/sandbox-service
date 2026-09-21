package net.osslabz.sandbox;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.zalando.logbook.HeaderFilter;
import org.zalando.logbook.HttpHeaders;


@Configuration
public class LogbookConfig {

    @Bean
    public HeaderFilter headerFilter() {
        return headers -> HttpHeaders.empty();
    }
}