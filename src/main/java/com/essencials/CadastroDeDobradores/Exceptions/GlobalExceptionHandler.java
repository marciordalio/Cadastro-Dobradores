package com.essencials.CadastroDeDobradores.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DobradorNaoEncontradoException.class) //"catch"
    public ResponseEntity<String> handlerNotFound (DobradorNaoEncontradoException e){ //retorno
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(e.getMessage());
    }


    @ExceptionHandler(MissaoNaoEncontrada.class)
    public ResponseEntity<String> handleNotFound(MissaoNaoEncontrada e){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(e.getMessage());
    }
}
