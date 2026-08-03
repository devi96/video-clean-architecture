package co.com.bancolombia.api;

import co.com.bancolombia.model.videomodel.VideoModel;
import co.com.bancolombia.usecase.video.VideoUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(value = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class ApiRest {
    private final VideoUseCase videoUseCase;

    @GetMapping(path = "/getAll")
    public Flux<VideoModel> commandName() {
        return videoUseCase.getAll();
    }

    @PostMapping(path = "/create")
    public Mono<VideoModel> create(@RequestBody VideoModel postModel) {
        return this.videoUseCase.create(postModel);
    }

    @GetMapping("/nombre/{nombre}")
    public Flux<VideoModel> update(@PathVariable("nombre") String nombre) {
        return this.videoUseCase.findByNombre(nombre);
    }

    @DeleteMapping("delete/{id}")
    public Mono<Void> delete(@PathVariable("id") Integer id) {
        return this.videoUseCase.delete(id);
    }
}
