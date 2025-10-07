package ru.ncolorx.study.service.a.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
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
    log.info("Saving message to MongoDB {}", message);
    IncomingMessage savedMessage = messageRepository.save(message);
    log.info("Message saved with id={}", savedMessage.getId());
    MessageRequest request = messageMapper.map(savedMessage);
    log.info("Message converted {}", request);
    log.info("Sending to ServiceB {}", serviceBUrl);
    try{
    restTemplate.postForObject(serviceBUrl, request, Void.class);
    log.info("Message successfully sent");}
    catch (RestClientException e) {
        log.error("Error sending to ServiceB {}", e.getMessage(), e);
    }
}

}
