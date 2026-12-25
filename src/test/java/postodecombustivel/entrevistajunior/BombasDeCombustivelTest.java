package postodecombustivel.entrevistajunior;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import postodecombustivel.entrevistajunior.Repository.AbastecimentoRepository;
import postodecombustivel.entrevistajunior.Repository.TiposdeCombustivelRepository;
import postodecombustivel.entrevistajunior.Service.TiposdeCombustivelService;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BombasDeCombustivelTest {

    @Mock
    private TiposdeCombustivelRepository tiposdeCombustivelRepository;


    @InjectMocks
    private TiposdeCombustivelService tiposdeCombustivelService;

    @Test
    void devedeletar(){


        Integer id = 1;

        tiposdeCombustivelService.deletar(id);

        verify(tiposdeCombustivelRepository).deleteById(id);


    }
}
