package postodecombustivel.entrevistajunior.Entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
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

    @NotBlank(message = "é necessario que o tipo de combustivel tenha um nome")
    private String nome;

    @Column(name = "preco_por_litro")
    @NotBlank(message = "é obrigatorio o valor por litro")
    @Positive(message = "o valor precisa ser positivo")
    private BigDecimal precoporlitro;
}
