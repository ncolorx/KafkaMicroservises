package ru.ncolorx.study.service.c.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.ncolorx.study.service.c.dto.OutgoingMessage;
import ru.ncolorx.study.service.c.dto.RequestMessage;
import ru.ncolorx.study.service.c.kafka.OutTopicSender;
import ru.ncolorx.study.service.c.service.MessageServiceC;

@RestController
@RequestMapping("/api")
@Slf4j
public class MessageController {
    private final MessageServiceC messageService;
    private final OutTopicSender outTopicSender;

    @Autowired
    public MessageController(MessageServiceC messageService, OutTopicSender outTopicSender) {
        this.messageService = messageService;
        this.outTopicSender = outTopicSender;
    }

    @PostMapping("/process")
    public ResponseEntity<String> processMessage(@RequestBody RequestMessage message) {
        log.info("Received message from Service B: {}", message);
        OutgoingMessage outgoingMessage = messageService.proccessOutgoingMessage(message);
        outTopicSender.send("out", outgoingMessage);

        return ResponseEntity.status(HttpStatus.OK).body("The message has been successfully added to the database.");

    }

}
