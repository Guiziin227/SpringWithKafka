package com.example.consumer1.service;

import com.example.consumer1.record.OrderRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @KafkaListener(topicPartitions = @TopicPartition(topic = "gui-order-processed", partitions = {"1"}),containerFactory = "orderKafkaListenerContainerFactory")
    public void orderListener(OrderRecord order){
        System.out.println("Received order 01: " + order);
    }
}
