package com.school.producer.service;


import com.school.producer.model.Student;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Slf4j
@Service

public class MessagingService {
    @Value("${rabbitmq.routing_key}")
    private String key;
    @Value("${rabbitmq.exchange.name}")
    private String exchange;
    RabbitTemplate rabbitTemplate;
    MessageConverter converter;
    MessagingService(RabbitTemplate rabbitTemplate,MessageConverter converter){
        this.rabbitTemplate=rabbitTemplate;
        this.converter=converter;
    }
    public ResponseEntity<String> send(Student st){
        rabbitTemplate.setMessageConverter(converter);
        try{
            rabbitTemplate.convertAndSend(exchange,key,st);
        }
        catch(Exception e){
            log.info(e.getMessage());
        }
        return ResponseEntity.ok("message sent successfully");
    }
}
