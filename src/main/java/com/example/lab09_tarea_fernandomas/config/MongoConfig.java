package com.example.lab09_tarea_fernandomas.config;

import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.core.convert.DefaultMongoTypeMapper;
import org.springframework.data.mongodb.core.convert.MappingMongoConverter;

public class MongoConfig {

    @Bean
    public MappingMongoConverter mappingMongoConverter(MappingMongoConverter converter){
        converter.setTypeMapper(new DefaultMongoTypeMapper(null));
        return converter;
    }
}
