package com.rggt.proyect.feriadoapi.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class FeriadosConfiguration {

    @Bean //Spring creará y administrará esta instancia de RestTemplate con el @Autowired
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
