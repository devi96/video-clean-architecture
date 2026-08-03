package co.com.bancolombia.config;

import co.com.bancolombia.VideoRedis;
import co.com.bancolombia.model.videomodel.VideoModel;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.ReactiveRedisConnectionFactory;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;

@Configuration
public class RedisConfig {

    @Bean
    public ReactiveRedisTemplate<String, VideoRedis> reactiveRedisTemplate(
            ReactiveRedisConnectionFactory connectionFactory,
            ObjectMapper objectMapper) {

        Jackson2JsonRedisSerializer<VideoRedis> serializer =
                new Jackson2JsonRedisSerializer<>(objectMapper, VideoRedis.class);

        RedisSerializationContext.SerializationPair<VideoRedis> pair =
                RedisSerializationContext.SerializationPair.fromSerializer(serializer);

        RedisSerializationContext<String, VideoRedis> context =
                RedisSerializationContext
                        .<String, VideoRedis>newSerializationContext(RedisSerializer.string())
                        .value(pair)
                        .hashKey(RedisSerializer.string())
                        .hashValue(pair)
                        .build();

        return new ReactiveRedisTemplate<>(connectionFactory, context);
    }
}