package com.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import java.util.Map;

@Data
@Component
@ConfigurationProperties(prefix = "kafka")
public class KeyStoresConfig {

    private Map<String, KeystoreConfig> keystores;

    @Data
    public static class KeystoreConfig {
        private String file;
        private String password;
    }
}