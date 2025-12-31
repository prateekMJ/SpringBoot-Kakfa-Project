package com.kafkademo.springbootkafkademo.controller;

import com.kafkademo.springbootkafkademo.model.FoodItem;
import com.kafkademo.springbootkafkademo.service.ProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class KafkaProducerController {

    @Autowired
    private ProducerService producerService;

    @PostMapping("/kafkaproducer")
    public ResponseEntity<String> sendMessage(@RequestBody FoodItem foodItem) {
        producerService.sendMessageToKafka(foodItem);
        return new ResponseEntity<>("success", HttpStatus.OK);
    }
}
