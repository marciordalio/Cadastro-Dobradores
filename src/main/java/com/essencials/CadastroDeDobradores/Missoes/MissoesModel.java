package com.essencials.CadastroDeDobradores.Missoes;

import com.essencials.CadastroDeDobradores.Dobradores.DobradorModel;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MissoesModel {

    @Id
    private Long id;

    private String nome;
    private String dificuldade;


    //uma missao varios dobradores
    @OneToMany(mappedBy = "missao")
    private List<DobradorModel> dobradores;

}
