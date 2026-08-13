package com.essencials.CadastroDeDobradores.Missoes;
import com.essencials.CadastroDeDobradores.Dobradores.DobradorModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MissaoDTO {

    private Long id;
    private String nome;
    private String dificuldade;
    private List<DobradorModel> dobradores;

}
