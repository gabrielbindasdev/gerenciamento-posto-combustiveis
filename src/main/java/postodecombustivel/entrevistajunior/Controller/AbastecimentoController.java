package postodecombustivel.entrevistajunior.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import postodecombustivel.entrevistajunior.Entity.Abastecimento;
import postodecombustivel.entrevistajunior.Repository.AbastecimentoRepository;
import postodecombustivel.entrevistajunior.Service.AbastecimentoService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/abastecimento")
public class AbastecimentoController {

    private final AbastecimentoService abastecimentoService;

    @PostMapping
    public ResponseEntity<Void> abastecer(@Valid @RequestParam Integer idBomba, @RequestParam Long quantidadeLitros) {

        abastecimentoService.abastecer(idBomba, quantidadeLitros);

        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<Abastecimento>> listarAbastecimentos() {
        return ResponseEntity.ok(abastecimentoService.mostrartodos());
    }


}
