package com.essencials.CadastroDeDobradores.Dobradores;

import org.springframework.stereotype.Component;

@Component
public class DobradorMapper {

    public DobradorModel map(DobradorDTO dobradorDTO){

        DobradorModel dobrador = new DobradorModel();
        dobrador.setId(dobradorDTO.getId());
        dobrador.setNome(dobradorDTO.getNome());
        dobrador.setEmail(dobradorDTO.getEmail());
        dobrador.setMissao(dobradorDTO.getMissao());
        dobrador.setImgUrl(dobradorDTO.getImgUrl());
        dobrador.setIdade(dobradorDTO.getIdade());
        dobrador.setGrauDominio(dobradorDTO.getGrauDominio());
        return dobrador;
    }

    public DobradorDTO map(DobradorModel dobradorModel){

        DobradorDTO dobrador = new DobradorDTO();
        dobrador.setId(dobradorModel.getId());
        dobrador.setNome(dobradorModel.getNome());
        dobrador.setEmail(dobradorModel.getEmail());
        dobrador.setMissao(dobradorModel.getMissao());
        dobrador.setImgUrl(dobradorModel.getImgUrl());
        dobrador.setIdade(dobradorModel.getIdade());
        dobrador.setGrauDominio(dobradorModel.getGrauDominio());
        return dobrador;
    }
}
