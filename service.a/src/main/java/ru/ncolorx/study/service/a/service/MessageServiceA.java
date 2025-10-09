package ru.ncolorx.study.service.a.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import ru.ncolorx.study.service.a.dto.MessageRequest;
import ru.ncolorx.study.service.a.mapper.MessageMapper;
import ru.ncolorx.study.service.a.model.IncomingMessage;
import ru.ncolorx.study.service.a.repository.MessageRepository;

@Slf4j
@Service
public class MessageServiceA {
    private final RestTemplate restTemplate;
    private final MessageMapper messageMapper;
    private final MessageRepository messageRepository;

    @Value("${service-b.url}")
    private String serviceBUrl;

    @Autowired
    public MessageServiceA(RestTemplate restTemplate, MessageMapper messageMapper, MessageRepository messageRepository) {
        this.restTemplate = restTemplate;
        this.messageMapper = messageMapper;
        this.messageRepository = messageRepository;
    }


    public void processIncomingMessage(IncomingMessage message) {
        log.info("Received message for processing, id={}", message.getId());

        try {
            IncomingMessage savedMessage = messageRepository.save(message);
            log.debug("Message saved to MongoDB: {}", savedMessage);

            MessageRequest request = messageMapper.map(savedMessage);

            restTemplate.postForObject(serviceBUrl, request, Void.class);
            log.info("Successfully forwarded message id={} to Service B", savedMessage.getId());

        } catch (RestClientException e) {
            log.error("Error sending to ServiceB {}", e.getMessage(), e);
        }
    }

}
