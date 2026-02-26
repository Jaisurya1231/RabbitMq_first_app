package com.school.consumer.service;

import com.school.consumer.model.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class RabbitMQListenner {
    @RabbitListener(queues = "${rabbitmq.queue.name}")
    public void consume(Student st){
        log.info(st.toString());
    }
}
