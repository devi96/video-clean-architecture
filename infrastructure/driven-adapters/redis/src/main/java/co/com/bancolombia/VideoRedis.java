package co.com.bancolombia;

import co.com.bancolombia.model.videomodel.Categoria;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

@RedisHash("videos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VideoRedis {

    @Id
    private Integer id;

    private String nombre;
    private Float precio;
    private Integer stock;
    private Categoria categoria;
}