package ru.ncolorx.study.service.a.dto;


import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MessageRequest {
    private String text;
    private String type;
}
