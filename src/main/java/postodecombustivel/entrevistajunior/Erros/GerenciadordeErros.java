package postodecombustivel.entrevistajunior.Erros;

import jdk.jfr.Enabled;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Configuration
@RestControllerAdvice
public class GerenciadordeErros {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> errorvalid(MethodArgumentNotValidException e){


        String mensagem = e.getFieldError().getDefaultMessage();

        return  ResponseEntity.badRequest().body(mensagem);
    }

    @ExceptionHandler(IdNaoEncontrado.class)
    public ResponseEntity<String> idNaoEncontrado(IdNaoEncontrado e){

        return ResponseEntity.badRequest().body(e.getMessage());

    }
}
