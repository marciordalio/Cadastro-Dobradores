package com.essencials.CadastroDeDobradores.Dobradores;


import com.essencials.CadastroDeDobradores.Missoes.MissaoModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "tb_cadastro")
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString(exclude = "missao")
public class DobradorModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(unique = true, name = "email")
    private String email;

    @Column(name = "nome")
    private String nome;

    @Column(name = "idade")
    private int idade;

    @Column(name = "img_url")
    private String imgUrl;

    @Column(name = "grau_dominio")
    private String grauDominio;

    //um ninja tem uma unica missão
    @ManyToOne
    @JoinColumn(name = "missao_id")
    private MissaoModel missao;

}

//TESTE AMEND