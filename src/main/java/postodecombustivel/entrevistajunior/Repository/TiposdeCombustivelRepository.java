package postodecombustivel.entrevistajunior.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import postodecombustivel.entrevistajunior.Entity.Abastecimento;
import postodecombustivel.entrevistajunior.Entity.TiposdeCombustivel;

public interface TiposdeCombustivelRepository extends JpaRepository<TiposdeCombustivel, Integer> {
}
