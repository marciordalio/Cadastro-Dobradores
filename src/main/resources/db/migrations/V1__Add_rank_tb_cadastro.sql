-- V1__criar_tabela_cadastro.sql
CREATE TABLE tb_cadastro (
   id BIGSERIAL PRIMARY KEY,
   email VARCHAR(255) NOT NULL UNIQUE,
   nome VARCHAR(255) NOT NULL,
   idade INTEGER NOT NULL,
   img_url VARCHAR(255),
   missao_id BIGINT,
   CONSTRAINT fk_missao FOREIGN KEY (missao_id) REFERENCES tb_missoes(id)
);





