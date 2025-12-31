package com.kafkademo.springbootkafkademo.service;

import com.kafkademo.springbootkafkademo.model.FoodItem;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {

    @KafkaListener(topics = "foods" , groupId = "foods-group")
    public void consume(FoodItem foodItem) {
        System.out.println(foodItem.toString());
    }
}
