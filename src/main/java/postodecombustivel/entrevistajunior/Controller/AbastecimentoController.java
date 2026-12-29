package postodecombustivel.entrevistajunior.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Abastecimento", description = "gereciador das bombas de combustivel")
public class AbastecimentoController {

    private final AbastecimentoService abastecimentoService;

    @PostMapping
    @Operation(
            summary = "Realizar abastecimento",
            description = "Realiza um abastecimento informando o ID da bomba e a quantidade de litros."
    )
    public ResponseEntity<Void> abastecer(@Valid @RequestParam Integer idBomba, @RequestParam Long quantidadeLitros) {

        abastecimentoService.abastecer(idBomba, quantidadeLitros);

        return ResponseEntity.ok().build();
    }

    @GetMapping
    @Operation(
            summary = "Mostrar todos os abastecimentos do posto",
            description = "Retorna todos os abastecimentos que ja foram feitos no posto"
    )
    public ResponseEntity<List<Abastecimento>> listarAbastecimentos() {
        return ResponseEntity.ok(abastecimentoService.mostrartodos());
    }


}
