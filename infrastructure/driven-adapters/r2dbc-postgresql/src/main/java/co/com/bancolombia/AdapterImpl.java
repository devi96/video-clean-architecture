package co.com.bancolombia;

import co.com.bancolombia.model.videomodel.VideoModel;
import co.com.bancolombia.model.videomodel.gateways.VideoModelRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
@RequiredArgsConstructor
public class AdapterImpl implements VideoModelRepository {

    private final MyReactiveRepository myReactiveRepository;

    @PostConstruct
    public void init() {
        System.out.println("========== ESTOY EN EL ADAPTER R2DBC ==========");
    }

    @Override
    public Flux<VideoModel> getAll() {
        return myReactiveRepository.findAll().map(e ->
                VideoModel.builder()
                        .id(e.getId())
                        .nombre(e.getNombre())
                        .precio(e.getPrecio())
                        .stock(e.getStock())
                        .categoria(e.getCategoria())
                        .build());
    }

    @Override
    public Mono<VideoModel> update(VideoModel postModelUpdate) {
        return myReactiveRepository
                .findById(postModelUpdate.getId())
                    .flatMap(e -> myReactiveRepository.save(Video.builder()
                            .id(e.getId())
                            .nombre(e.getNombre())
                            .precio(e.getPrecio())
                            .stock(e.getStock())
                            .categoria(e.getCategoria())
                            .build())).map(m ->
                        VideoModel.builder()
                                .id(m.getId())
                                .nombre(m.getNombre())
                                .precio(m.getPrecio())
                                .build());
    }

    @Override
    public Mono<Void> delete(Integer idPostModel) {
        return myReactiveRepository.deleteById(idPostModel);
    }

    @Override
    public Mono<VideoModel> create(VideoModel postModel) {
        return myReactiveRepository.save(Video.builder()
                        .id(postModel.getId())
                        .nombre(postModel.getNombre())
                        .precio(postModel.getPrecio())
                        .stock(postModel.getStock())
                        .categoria(postModel.getCategoria())
                        .build()).map(m ->
                VideoModel.builder()
                                .id(m.getId())
                                .nombre(m.getNombre())
                                .precio(m.getPrecio())
                                .stock(m.getStock())
                                .categoria(m.getCategoria())
                                .build());
    }

    @Override
    public Flux<VideoModel> findByNombre(String title) {
        return myReactiveRepository.findByNombre(title).map(e ->
                VideoModel.builder()
                        .id(e.getId())
                        .nombre(e.getNombre())
                        .precio(e.getPrecio())
                        .stock(e.getStock())
                        .categoria(e.getCategoria())
                        .build());

    }
}
