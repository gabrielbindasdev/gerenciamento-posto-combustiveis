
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
import postodecombustivel.entrevistajunior.Entity.TiposdeCombustivel;
import postodecombustivel.entrevistajunior.Service.TiposdeCombustivelService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tipos-combustivel")
@Tag(name = "Tipos de Combustível", description = "Gerenciamento dos tipos de combustível disponíveis no posto")
public class TiposDeCombustivelController {

    private final TiposdeCombustivelService tiposdeCombustivelService;

    @PostMapping
    @Operation(
            summary = "Cadastrar tipo de combustível",
            description = "Cadastra um novo tipo de combustível no sistema."
    )
    public ResponseEntity<Void> criarTipo(
            @Valid @RequestBody TiposdeCombustivel tiposdeCombustivel) {

        tiposdeCombustivelService.cadastrartipo(tiposdeCombustivel);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    @Operation(
            summary = "Listar tipos de combustível",
            description = "Retorna todos os tipos de combustível cadastrados."
    )
    public ResponseEntity<List<TiposdeCombustivel>> listarTipos() {

        return ResponseEntity.ok(
                tiposdeCombustivelService.mostrartodas()
        );
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Buscar tipo de combustível por ID",
            description = "Busca um tipo de combustível utilizando seu identificador."
    )
    public TiposdeCombustivel peloid(@PathVariable Integer id) {
        return tiposdeCombustivelService.buscarpeloid(id);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Excluir tipo de combustível",
            description = "Remove um tipo de combustível utilizando seu identificador."
    )
    public ResponseEntity<Void> deletartipo(@PathVariable Integer id) {

        tiposdeCombustivelService.deletar(id);

        return ResponseEntity.noContent().build();
    }
}
