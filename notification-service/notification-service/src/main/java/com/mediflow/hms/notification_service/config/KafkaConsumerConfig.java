package com.mediflow.hms.notification_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

@Configuration
public class KafkaConsumerConfig {
    @Bean
    public DefaultErrorHandler errorHandler() {
        FixedBackOff backOff = new FixedBackOff(2000L, 3);
        return new DefaultErrorHandler(backOff);
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, Object> kafkaListenerContainerFactory(ConsumerFactory<String, Object> factory){
        ConcurrentKafkaListenerContainerFactory<String, Object> factoryBean = new ConcurrentKafkaListenerContainerFactory<>();
        factoryBean.setConsumerFactory(factory);
        factoryBean.setCommonErrorHandler(errorHandler());
        return factoryBean;
    }
}
