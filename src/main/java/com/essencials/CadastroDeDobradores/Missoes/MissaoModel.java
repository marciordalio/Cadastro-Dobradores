package com.essencials.CadastroDeDobradores.Missoes;

import com.essencials.CadastroDeDobradores.Dobradores.DobradorModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tb_missoes")
public class MissaoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "dificuldade")
    private String dificuldade;

    //uma missao varios dobradores
    @OneToMany(mappedBy = "missao")
    @JsonIgnore
    private List<DobradorModel> dobradores;

}
