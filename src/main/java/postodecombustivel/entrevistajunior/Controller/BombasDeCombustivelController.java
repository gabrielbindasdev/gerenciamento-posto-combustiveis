
package postodecombustivel.entrevistajunior.Controller;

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
public class BombasDeCombustivelController {

    private final BombasDeCombustivelService bombasDeCombustivelService;

    @PostMapping
    public ResponseEntity<Void> criarBomba(@Valid
            @RequestBody BombasDeCombustivel bombasDeCombustivel) {

        bombasDeCombustivelService.criarbomba(bombasDeCombustivel);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<BombasDeCombustivel>> mostrartodas(){
        return ResponseEntity.ok(bombasDeCombustivelService.mostrartodas());
    }

    @GetMapping("/{id}")
    public BombasDeCombustivel buscarpeloid(@Valid @PathVariable Integer id){
        return bombasDeCombustivelService.buscarpeloid(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@Valid @PathVariable Integer id){
         bombasDeCombustivelService.deletar(id);

         return ResponseEntity.noContent().build();
    }


}
