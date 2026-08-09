package com.essencials.CadastroDeDobradores.Dobradores;

import com.essencials.CadastroDeDobradores.Missoes.MissoesModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DobradorDTO {

    private Long id;
    private String email;
    private String nome;
    private int idade;
    private String imgUrl;
    private MissoesModel missao;
    private String grauDominio;
}
