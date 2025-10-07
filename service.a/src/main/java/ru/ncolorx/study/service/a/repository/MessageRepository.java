package ru.ncolorx.study.service.a.repository;


import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import ru.ncolorx.study.service.a.model.IncomingMessage;

@Repository
public interface MessageRepository extends MongoRepository<IncomingMessage, String > {

}
