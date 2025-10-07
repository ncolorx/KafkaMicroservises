package ru.ncolorx.study.service.b.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import ru.ncolorx.study.service.b.dto.RequestMessage;

@Configuration
public class RedisConfig {

    @Bean
    public RedisTemplate<String, RequestMessage> redisTemplate(RedisConnectionFactory redisConnectionFactory) {
        RedisTemplate<String, RequestMessage> template = new RedisTemplate<>();
        template.setConnectionFactory(redisConnectionFactory);
        return template;
    }
}
