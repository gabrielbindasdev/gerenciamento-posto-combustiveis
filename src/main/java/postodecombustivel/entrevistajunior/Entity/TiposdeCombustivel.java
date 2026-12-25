package postodecombustivel.entrevistajunior.Entity;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name= "tipos_de_combustivel")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TiposdeCombustivel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nome;

    @Column(name = "preco_por_litro")
    private BigDecimal precoporlitro;
}
