package ru.ncolorx.study.service.c.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.ncolorx.study.service.c.model.MessageEntity;

public interface MessageRepositoryC extends JpaRepository<MessageEntity, Long> {


}
