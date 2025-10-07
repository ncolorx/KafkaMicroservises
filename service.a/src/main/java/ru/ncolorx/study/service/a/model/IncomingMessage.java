package ru.ncolorx.study.service.a.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
@NoArgsConstructor
public class IncomingMessage {
    @Id
    private String id;

    private String text;
    private String shippingDate;
    private String type;
}
