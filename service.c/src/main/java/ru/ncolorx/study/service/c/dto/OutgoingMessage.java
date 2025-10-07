package ru.ncolorx.study.service.c.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OutgoingMessage {
    private String message;
    private String type;
}
