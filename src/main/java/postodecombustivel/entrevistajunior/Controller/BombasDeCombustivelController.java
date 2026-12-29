
package postodecombustivel.entrevistajunior.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import postodecombustivel.entrevistajunior.Entity.BombasDeCombustivel;
import postodecombustivel.entrevistajunior.Service.BombasDeCombustivelService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bombas")
@Tag(name = "Bombas de Combustível", description = "Gerenciamento das bombas de combustível do posto")
public class BombasDeCombustivelController {

    private final BombasDeCombustivelService bombasDeCombustivelService;

    @PostMapping
    @Operation(
            summary = "Cadastrar bomba",
            description = "Cadastra uma nova bomba de combustível no posto."
    )
    public ResponseEntity<Void> criarBomba(
            @Valid @RequestBody BombasDeCombustivel bombasDeCombustivel) {

        bombasDeCombustivelService.criarbomba(bombasDeCombustivel);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    @Operation(
            summary = "Listar bombas",
            description = "Retorna todas as bombas de combustível cadastradas."
    )
    public ResponseEntity<List<BombasDeCombustivel>> mostrartodas() {
        return ResponseEntity.ok(bombasDeCombustivelService.mostrartodas());
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Buscar bomba por ID",
            description = "Busca uma bomba de combustível utilizando seu identificador."
    )
    public BombasDeCombustivel buscarpeloid(@PathVariable Integer id) {
        return bombasDeCombustivelService.buscarpeloid(id);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Excluir bomba",
            description = "Exclui uma bomba de combustível utilizando seu ID."
    )
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        bombasDeCombustivelService.deletar(id);

        return ResponseEntity.noContent().build();
    }
}
