
package postodecombustivel.entrevistajunior.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "abastecimento")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Abastecimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "bomba_combustivel_id")
    private BombasDeCombustivel bombaCombustivel;

    @PastOrPresent
    @NotBlank(message = "é obrigatorio a passar a data de abastecimento no passado ou presente datas futuras não serão aceitas")
    @Column(name = "data_abastecimento")
    private LocalDate dataAbastecimento;

    @Column(name = "valor_total")
    private BigDecimal valorTotal;

    @NotNull(message = "é obrigatorio inserir a quantidade de litros abastecidos")
    @Column(name = "quantidade_litros")
    private Long quantidadeLitros;
}
