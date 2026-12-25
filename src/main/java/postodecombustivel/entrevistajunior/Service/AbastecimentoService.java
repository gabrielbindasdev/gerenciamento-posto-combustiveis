package postodecombustivel.entrevistajunior.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import postodecombustivel.entrevistajunior.Entity.Abastecimento;
import postodecombustivel.entrevistajunior.Entity.BombasDeCombustivel;
import postodecombustivel.entrevistajunior.Repository.AbastecimentoRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AbastecimentoService {

    private final AbastecimentoRepository abastecimentoRepository;
    private final BombasDeCombustivelService bombasDeCombustivelService;

    public Abastecimento abastecer(Integer idbomba, Long qunatidadeLitros) {
        BombasDeCombustivel bomba = bombasDeCombustivelService.buscarpeloid(idbomba);

        BigDecimal total = bomba.getTiposdeCombustivel().getPrecoporlitro().multiply(BigDecimal.valueOf(qunatidadeLitros));

        Abastecimento build = Abastecimento.builder().bombaCombustivel(bomba).dataAbastecimento(LocalDate.now()).valorTotal(total).quantidadeLitros(qunatidadeLitros).build();

        return abastecimentoRepository.save(build);

    }

    public List<Abastecimento> mostrartodos(){
        return abastecimentoRepository.findAll();
    }


}
