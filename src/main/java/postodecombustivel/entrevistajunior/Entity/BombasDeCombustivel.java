package postodecombustivel.entrevistajunior.Entity;


import jakarta.persistence.*;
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

    private String nome;

   @ManyToOne
   @JoinColumn(name = "combustivel_id")
    private TiposdeCombustivel tiposdeCombustivel;


}
