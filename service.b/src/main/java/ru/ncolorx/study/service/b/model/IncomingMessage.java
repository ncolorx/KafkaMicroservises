package ru.ncolorx.study.service.b.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

@RedisHash("message")
@Data
@NoArgsConstructor
public class IncomingMessage {
    @Id
    private String id;
    private String type;
    private String message;
    private String shippingDate;
}
