package org.example.cineapi.handler;

import org.example.cineapi.exception.RecursoNaoEncontradoException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

public class GlobalExceptionHadler {
    @ExceptionHandler (MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> tratarValidacao(MethodArgumentNotValidException ex){
        Map<String, String> erros = new HashMap<>();


        ex.getBindingResult().getFieldErrors().forEach(
                erro -> erros.put(erro.getField(), erro.getDefaultMessage())
        );
        return ResponseEntity.badRequest().body(erros);

    }
    @ExceptionHandler (RecursoNaoEncontradoException.class)
    public ResponseEntity<Map<String, String>> tratarRecursosNaoEncontrado(RecursoNaoEncontradoException ex){
        Map<String, String> erro = new HashMap<>();
        erro.put("erro", ex.getLocalizedMessage());

        return ResponseEntity.status(404).body(erro);
    }
}
