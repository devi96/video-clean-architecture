package co.com.bancolombia.model.videomodel.gateways;

import co.com.bancolombia.model.videomodel.VideoModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface VideoModelRepository {

    Flux<VideoModel> getAll();

    Mono<VideoModel> update(VideoModel videoModelUpdate);

    Mono<Void> delete(Integer idVideoModel);

    Mono<VideoModel> create(VideoModel videoModel);

    Flux<VideoModel> findByNombre(String title);

}
