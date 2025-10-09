package ru.ncolorx.study.service.b.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import ru.ncolorx.study.service.b.dto.OutgoingMessage;
import ru.ncolorx.study.service.b.dto.RequestMessage;
import ru.ncolorx.study.service.b.mapper.MessageMapper;
import ru.ncolorx.study.service.b.model.IncomingMessage;


import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class MessageServiceB {
    private final RedisTemplate<String, RequestMessage> redisTemplate;
    private final RestTemplate restTemplate;
    private final MessageMapper messageMapper;

    @Value("${service-c.url}")
    private String serviceCUrl;

    @Autowired
    public MessageServiceB(RedisTemplate<String, RequestMessage> redisTemplate, RestTemplate restTemplate, MessageMapper messageMapper) {
        this.redisTemplate = redisTemplate;
        this.restTemplate = restTemplate;
        this.messageMapper = messageMapper;
    }


    public void handleMessage(RequestMessage message) {
        log.info("Received message from Service A (type={})", message.getType());
        IncomingMessage incomingMessage = messageMapper.mapIn(message);


        if ("important".equalsIgnoreCase(incomingMessage.getType())) {
            log.info("Caching message {} with TTL 5 min", incomingMessage.getId());
            redisTemplate.opsForValue().set(incomingMessage.getId(), message, 5, TimeUnit.MINUTES);
        }

        try {
            OutgoingMessage outgoingMessage = messageMapper.mapOut(incomingMessage);
            restTemplate.postForObject(serviceCUrl, outgoingMessage, Void.class);
            log.info("Message processed successfully.");
        } catch (RestClientException e) {
            log.error("Error sending to serviceC {}", e.getMessage());
        }

    }


}
