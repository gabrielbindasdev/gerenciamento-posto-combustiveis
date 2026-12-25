package postodecombustivel.entrevistajunior.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import postodecombustivel.entrevistajunior.Entity.Abastecimento;
import postodecombustivel.entrevistajunior.Entity.BombasDeCombustivel;

public interface BombasDeCombustivelRepository extends JpaRepository<BombasDeCombustivel, Integer> {
}
