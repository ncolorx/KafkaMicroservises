package ru.ncolorx.study.service.c.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import ru.ncolorx.study.service.c.dto.OutgoingMessage;
import ru.ncolorx.study.service.c.dto.RequestMessage;
import ru.ncolorx.study.service.c.mapper.MessageMapper;
import ru.ncolorx.study.service.c.model.MessageEntity;
import ru.ncolorx.study.service.c.repository.MessageRepositoryC;

@Service
@Slf4j
public class MessageServiceC {
    private final MessageRepositoryC messageRepository;
    private final RestTemplate restTemplate;
    private final MessageMapper messageMapper;

    public MessageServiceC(MessageRepositoryC messageRepository, RestTemplate restTemplate, MessageMapper messageMapper) {
        this.messageRepository = messageRepository;
        this.restTemplate = restTemplate;
        this.messageMapper = messageMapper;
    }

    @Transactional
    public OutgoingMessage proccessOutgoingMessage(RequestMessage requestMessage) {
        MessageEntity messageEntity =  messageMapper.mapIn(requestMessage);
        log.info("Saving message to PostgreSQL: {}", requestMessage);
        messageRepository.save(messageEntity);
        log.info("Message successfully saved with id={}", messageEntity.getId());
        return messageMapper.mapOut(messageEntity);

    }


}
