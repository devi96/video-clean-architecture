package co.com.bancolombia.usecase.video;

import co.com.bancolombia.model.videomodel.VideoModel;
import co.com.bancolombia.model.videomodel.gateways.VideoCacheRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import co.com.bancolombia.model.videomodel.gateways.VideoModelRepository;

@RequiredArgsConstructor
public class VideoUseCase {

    private final VideoModelRepository videoRepository;
    private final VideoCacheRepository cacheRepository;

    public Flux<VideoModel> getAll() {
        return videoRepository.getAll();
    }

    public Mono<VideoModel> update(VideoModel videoModelUpdate) {
        return videoRepository.update(videoModelUpdate);
    }

    public Mono<Void> delete(Integer idVideoModel) {
        return videoRepository.delete(idVideoModel);
    }

    public Mono<VideoModel> create(VideoModel videoModel) {
        return videoRepository.create(videoModel);
    }

    public Flux<VideoModel> findByNombre(String nombre) {

        return cacheRepository.findByNombre(nombre)
                .switchIfEmpty(
                        videoRepository.findByNombre(nombre)
                                .flatMap(video ->
                                        cacheRepository.save(video)
                                                .thenReturn(video)
                                )
                );
    }
}
