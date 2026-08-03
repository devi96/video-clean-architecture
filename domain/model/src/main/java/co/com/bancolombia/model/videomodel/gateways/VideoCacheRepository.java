package co.com.bancolombia.model.videomodel.gateways;

import co.com.bancolombia.model.videomodel.VideoModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface VideoCacheRepository {

    Mono<VideoModel> get(Integer id);

    Mono<Void> save(VideoModel video);

    Mono<Void> delete(Integer id);

    Flux<VideoModel> findByNombre(String title);

}