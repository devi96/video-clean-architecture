package co.com.bancolombia;

import co.com.bancolombia.model.videomodel.VideoModel;
import co.com.bancolombia.model.videomodel.gateways.VideoCacheRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
@Component
public class AdapterImplRedis implements VideoCacheRepository {

    private final ReactiveRedisTemplate<String, VideoRedis> redisTemplate;

    @PostConstruct
    public void init() {
        System.out.println("========== ESTOY EN EL ADAPTER REDIS ==========");
    }

    @Override
    public Mono<VideoModel> get(Integer id) {

        return redisTemplate.opsForValue()
                .get(id.toString())
                .map(entity -> VideoModel.builder()
                        .id(entity.getId())
                        .nombre(entity.getNombre())
                        .precio(entity.getPrecio())
                        .stock(entity.getStock())
                        .categoria(entity.getCategoria())
                        .build());
    }

    @Override
    public Mono<Void> save(VideoModel video) {

        VideoRedis entity = VideoRedis.builder()
                .id(video.getId())
                .nombre(video.getNombre())
                .precio(video.getPrecio())
                .stock(video.getStock())
                .categoria(video.getCategoria())
                .build();

        return redisTemplate.opsForValue()
                .set(video.getId().toString(), entity)
                .then();
    }

    @Override
    public Mono<Void> delete(Integer id) {

        return redisTemplate.delete(id.toString())
                .then();
    }

    @Override
    public Flux<VideoModel> findByNombre(String title) {

        return redisTemplate.keys("*")
                .flatMap(redisTemplate.opsForValue()::get)
                .filter(entity -> entity.getNombre().equalsIgnoreCase(title))
                .map(entity -> VideoModel.builder()
                        .id(entity.getId())
                        .nombre(entity.getNombre())
                        .precio(entity.getPrecio())
                        .stock(entity.getStock())
                        .categoria(entity.getCategoria())
                        .build());
    }
}