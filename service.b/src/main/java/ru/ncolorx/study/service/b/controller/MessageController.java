package ru.ncolorx.study.service.b.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.ncolorx.study.service.b.dto.RequestMessage;
import ru.ncolorx.study.service.b.service.MessageServiceB;

@RestController
@RequestMapping("/api")
public class MessageController {
    private final MessageServiceB messageServiceB;

    @Autowired
    public MessageController(MessageServiceB messageServiceB) {
        this.messageServiceB = messageServiceB;
    }

    @PostMapping("/process")
    public ResponseEntity<String> processMessage(@RequestBody RequestMessage requestMessage) {
        messageServiceB.handleMessage(requestMessage);
        return ResponseEntity.status(HttpStatus.OK).body("The message was successfully received.");
    }


}
