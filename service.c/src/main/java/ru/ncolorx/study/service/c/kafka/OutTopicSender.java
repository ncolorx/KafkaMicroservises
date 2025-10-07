package ru.ncolorx.study.service.c.kafka;


import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import ru.ncolorx.study.service.c.dto.OutgoingMessage;



@Component
@Slf4j
public class OutTopicSender {
    private final KafkaTemplate<String, OutgoingMessage> kafkaTemplate;

    public OutTopicSender(KafkaTemplate<String, OutgoingMessage> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(String topic, OutgoingMessage message) {
        try {
            kafkaTemplate.send(topic, message).get();//блокировка потока?
            log.info("Sent message to topic {} -> {}", topic, message);
        } catch (Exception ex) {
            log.error("Failed to send message: {}", ex.getMessage(), ex);
        }

    }

}

