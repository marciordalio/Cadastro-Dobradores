package com.essencials.CadastroDeDobradores.Dobradores;


import com.essencials.CadastroDeDobradores.Missoes.MissoesModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tb_cadastro")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class DobradorModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String email;

    private String nome;
    private int idade;

    //um ninja tem uma unica missão
    @ManyToOne
    @JoinColumn(name = "missao_id")
    private MissoesModel missao;

}

//TESTE AMEND