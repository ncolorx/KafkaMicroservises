package ru.ncolorx.study.service.a.mapper;

import org.mapstruct.Mapper;
import ru.ncolorx.study.service.a.dto.MessageRequest;
import ru.ncolorx.study.service.a.model.IncomingMessage;

@Mapper(componentModel = "spring")
public interface MessageMapper {
    MessageRequest map(IncomingMessage message);
}
