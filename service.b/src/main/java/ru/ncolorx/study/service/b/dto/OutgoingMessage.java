package ru.ncolorx.study.service.b.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OutgoingMessage {
    private String type;
    private String message;
}
