
package postodecombustivel.entrevistajunior.Controller;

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
public class TiposDeCombustivelController {

    private final TiposdeCombustivelService tiposdeCombustivelService;

    @PostMapping
    public ResponseEntity<Void> criarTipo(@Valid
            @RequestBody TiposdeCombustivel tiposdeCombustivel) {

        tiposdeCombustivelService.cadastrartipo(tiposdeCombustivel);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<TiposdeCombustivel>> listarTipos() {

        return ResponseEntity.ok(
                tiposdeCombustivelService.mostrartodas()
        );

    }


    @GetMapping("/{id}")
    public TiposdeCombustivel peloid(@Valid @PathVariable Integer id) {
        return tiposdeCombustivelService.buscarpeloid(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Void> deletartipo(@Valid @PathVariable Integer id) {
        tiposdeCombustivelService.deletar(id);

        return ResponseEntity.noContent().build();

    }


}
