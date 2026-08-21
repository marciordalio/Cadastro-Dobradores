package com.essencials.CadastroDeDobradores.Exceptions;

public class MissaoNaoEncontrada extends RuntimeException {

    public MissaoNaoEncontrada(String message) {
        super(message);
    }

    public MissaoNaoEncontrada(Long id){
        super("Missão não encontrado com id: " + id);
    }
}
