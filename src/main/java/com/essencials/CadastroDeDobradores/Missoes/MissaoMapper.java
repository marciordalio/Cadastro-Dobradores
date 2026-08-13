package com.essencials.CadastroDeDobradores.Missoes;

import org.springframework.stereotype.Component;

@Component
public class MissaoMapper {

    public MissaoDTO map(MissaoModel missao){
        MissaoDTO missaoDTO = new MissaoDTO();
        missaoDTO.setId(missao.getId());
        missaoDTO.setDificuldade(missao.getDificuldade());
        missaoDTO.setNome(missao.getNome());
        missaoDTO.setDobradores(missao.getDobradores());
        return missaoDTO;
    }

    public MissaoModel map(MissaoDTO missao){
        MissaoModel missaoModel = new MissaoModel();
        missaoModel.setId(missao.getId());
        missaoModel.setDificuldade(missao.getDificuldade());
        missaoModel.setNome(missao.getNome());
        missaoModel.setDobradores(missao.getDobradores());
        return missaoModel;
    }
}
