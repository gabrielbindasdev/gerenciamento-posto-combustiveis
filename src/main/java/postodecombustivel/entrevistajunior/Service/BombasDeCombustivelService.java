package postodecombustivel.entrevistajunior.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import postodecombustivel.entrevistajunior.Entity.BombasDeCombustivel;
import postodecombustivel.entrevistajunior.Erros.IdNaoEncontrado;
import postodecombustivel.entrevistajunior.Repository.BombasDeCombustivelRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BombasDeCombustivelService {
    private final BombasDeCombustivelRepository repository;

    public void criarbomba(BombasDeCombustivel bombas){
        repository.save(bombas);
    }

    public void deletar(Integer id){

        if (!repository.existsById(id)){
            throw new IdNaoEncontrado("nenhum bomba com esse id foi cadastrada");
        }

        repository.deleteById(id);
    }

    public BombasDeCombustivel buscarpeloid(Integer id){
        return repository.findById(id).orElseThrow(() -> new IdNaoEncontrado("nenhum bomba com esse id foi cadastrada"));
    }

    public List<BombasDeCombustivel> mostrartodas(){
        return repository.findAll();
    }
}
