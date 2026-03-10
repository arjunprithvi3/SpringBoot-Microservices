package com.example.spring_kafka.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_kafka.Kafka.JsonKafkaProducer;
import com.example.spring_kafka.Model.User;

@RestController
@RequestMapping("/api/v1/kafka")
public class JsonMsgController {

    private final JsonKafkaProducer jsonKafkaProducer;

    public JsonMsgController(JsonKafkaProducer jsonKafkaProducer) {
        this.jsonKafkaProducer = jsonKafkaProducer;
    }

    // @PostMapping("/publish")
    // public ResponseEntity<String> sendMessageToKafkaTopic(@RequestBody User user)
    // {
    // jsonKafkaProducer.SendMessage(user);
    // return ResponseEntity.ok("Json Message sent to Kafka topic successfully") ;
    // }

    @PostMapping("/publish")
    public ResponseEntity<String> sendMessageToKafkaTopic(@RequestBody User user) {
        try {
            jsonKafkaProducer.SendMessage(user);
            return ResponseEntity.ok("Json Message sent to Kafka topic successfully");
        } catch (Exception e) {
            e.printStackTrace(); // IMPORTANT
            return ResponseEntity.status(500).body(e.getClass().getName() + ": " + e.getMessage());
        }
    }

}
