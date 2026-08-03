package co.com.bancolombia;

import co.com.bancolombia.model.videomodel.Categoria;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("videos")
class Video {

    @Id
    @Column("id")
    private Integer id;
    @Column("nombre")
    private String nombre;
    @Column("precio")
    private Float precio;
    @Column("stock")
    private Integer stock;
    @Column("categoria")
    private Categoria categoria;

}
