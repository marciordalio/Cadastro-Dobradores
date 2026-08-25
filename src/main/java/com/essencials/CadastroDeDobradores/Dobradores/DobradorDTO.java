package com.essencials.CadastroDeDobradores.Dobradores;

import com.essencials.CadastroDeDobradores.Missoes.MissaoModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = "missao")
public class DobradorDTO {

    private Long id;
    private String email;
    private String nome;
    private int idade;
    private String imgUrl;
    private MissaoModel missao;
    private String grauDominio;
}
