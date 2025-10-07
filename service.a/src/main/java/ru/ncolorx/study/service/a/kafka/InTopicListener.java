package ru.ncolorx.study.service.a.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import ru.ncolorx.study.service.a.model.IncomingMessage;
import ru.ncolorx.study.service.a.service.MessageServiceA;

@Component
@Slf4j
public class InTopicListener {
private final MessageServiceA messageServiceA;

@Autowired
public InTopicListener(MessageServiceA messageServiceA) {
    this.messageServiceA = messageServiceA;
}

    @KafkaListener(topics = "in", groupId = "service-a")
    public void listen(IncomingMessage incomingMessage) {
    log.info("Incoming message received from Kafka: {}", incomingMessage);
    messageServiceA.processIncomingMessage(incomingMessage);
    log.info("Message processed and forwarded to Service B: {}", incomingMessage);
    }

}
