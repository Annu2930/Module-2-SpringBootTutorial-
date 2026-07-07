package com.codingshuttle.springbootwebtutorial.configs;


import com.codingshuttle.springbootwebtutorial.dto.EmployeeDto;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {


    @Bean
    public ModelMapper getmodelMapper() {
        return new ModelMapper();

    }
}
