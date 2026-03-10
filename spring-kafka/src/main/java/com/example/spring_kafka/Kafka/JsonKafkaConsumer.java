package com.example.spring_kafka.Kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.spring_kafka.Model.User;

@Service
public class JsonKafkaConsumer {

    @KafkaListener(topics = "${spring.kafka.topic-json.name}", groupId = "myGroup")
    public void consume(User user) {
        System.out.println(String.format("Message received -> %s", user.toString()));
    }
    
}
