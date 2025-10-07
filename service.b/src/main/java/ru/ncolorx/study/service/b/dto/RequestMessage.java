package ru.ncolorx.study.service.b.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RequestMessage {
    private String message;
    private String type;
}
