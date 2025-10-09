package ru.ncolorx.study.service.c.mapper;

import org.mapstruct.Mapper;
import ru.ncolorx.study.service.c.dto.OutgoingMessage;
import ru.ncolorx.study.service.c.dto.RequestMessage;
import ru.ncolorx.study.service.c.model.MessageEntity;

@Mapper(componentModel = "spring")
public interface MessageMapper {
    MessageEntity mapIn(RequestMessage requestMessage);

    OutgoingMessage mapOut(MessageEntity messageEntity);
}
