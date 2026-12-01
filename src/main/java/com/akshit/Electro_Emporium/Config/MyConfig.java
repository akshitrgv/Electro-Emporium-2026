package com.akshit.Electro_Emporium.Config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyConfig {
    @Bean
    ModelMapper mapper(){
        return new ModelMapper();
    }
}
