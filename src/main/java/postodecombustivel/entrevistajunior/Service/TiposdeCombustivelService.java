package postodecombustivel.entrevistajunior.Service;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import postodecombustivel.entrevistajunior.Entity.TiposdeCombustivel;
import postodecombustivel.entrevistajunior.Erros.IdNaoEncontrado;
import postodecombustivel.entrevistajunior.Repository.TiposdeCombustivelRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TiposdeCombustivelService {

    private final TiposdeCombustivelRepository tiposdeCombustivelRepository;


    public void cadastrartipo(TiposdeCombustivel tiposdeCombustivel){
        tiposdeCombustivelRepository.save(tiposdeCombustivel);
    }

    public void deletar(Integer id){
        tiposdeCombustivelRepository.deleteById(id);
    }

    public TiposdeCombustivel buscarpeloid(Integer id){
        return tiposdeCombustivelRepository.findById(id).orElseThrow(() -> new IdNaoEncontrado("o id " + id + "nao foi cadastrado"));
    }

    public List<TiposdeCombustivel> mostrartodas(){
        return tiposdeCombustivelRepository.findAll();
    }

}
