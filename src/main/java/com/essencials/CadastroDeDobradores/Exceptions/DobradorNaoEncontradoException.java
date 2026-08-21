package com.essencials.CadastroDeDobradores.Exceptions;

public class DobradorNaoEncontradoException extends RuntimeException {

    //sem msg pronta passa ela
    public DobradorNaoEncontradoException(String message) {
        super(message);
    }

    //com msg pronta
    public DobradorNaoEncontradoException(Long id) {
        super("Dobrador não encontrado com id: " + id);
    }


}
