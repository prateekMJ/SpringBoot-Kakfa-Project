package com.kafkademo.springbootkafkademo.service;

import com.kafkademo.springbootkafkademo.model.FoodItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class ProducerService {

    @Autowired
    private KafkaTemplate<String , FoodItem> kafkaTemplate;

    public void sendMessageToKafka(FoodItem foodItem) {
        kafkaTemplate.send("foods" , "food" , foodItem);
        return;
    }
}
