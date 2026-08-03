package co.com.bancolombia.model.videomodel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@Builder(toBuilder = true)
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class VideoModel {

    private Integer id;
    private String nombre;
    private Float precio;
    private Integer stock;
    private Categoria categoria;
}
