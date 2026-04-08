package com.example.producer.service;

import com.example.producer.record.OrderRecord;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class OrderService {

    private final KafkaTemplate<String, OrderRecord> kafkaTemplateOrder;

    private final Random random = new Random();

    public OrderService(KafkaTemplate<String, OrderRecord> kafkaTemplateOrder) {
        this.kafkaTemplateOrder = kafkaTemplateOrder;
    }

    @SuppressWarnings("null")
    public void sendMessageOrder(OrderRecord orderRecord){
        int partition = random.nextInt(2);
        System.out.println("Sending order to partition: " + partition);
        kafkaTemplateOrder.send("gui-order-processed", partition, null, orderRecord);
    }

}
