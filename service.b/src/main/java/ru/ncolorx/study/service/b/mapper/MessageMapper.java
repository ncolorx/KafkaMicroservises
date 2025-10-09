package ru.ncolorx.study.service.b.mapper;

import org.mapstruct.Mapper;
import ru.ncolorx.study.service.b.dto.OutgoingMessage;
import ru.ncolorx.study.service.b.dto.RequestMessage;
import ru.ncolorx.study.service.b.model.IncomingMessage;


@Mapper
public interface MessageMapper {
    IncomingMessage mapIn(RequestMessage message);

    OutgoingMessage mapOut(IncomingMessage message);
}
