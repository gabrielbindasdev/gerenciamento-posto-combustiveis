package postodecombustivel.entrevistajunior.Entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name= "bombas_de_combustivel")

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BombasDeCombustivel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "é necessario que a bomba tenha um nome")
    private String nome;

   @ManyToOne
   @JoinColumn(name = "combustivel_id")
   private TiposdeCombustivel tiposdeCombustivel;


}
