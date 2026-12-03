-- Projeto Integrador - Plataforma de Streaming
-- Script do banco de dados (MySQL)

-- APAGA O BANCO ANTERIOR, CASO EXISTA
DROP DATABASE IF EXISTS PLATAFORMA;

-- CRIA O BANCO DE DADOS
CREATE DATABASE PLATAFORMA;
USE PLATAFORMA;


-- CRIACAO DAS TABELAS

-- tabela plano
CREATE TABLE PLANO (
    id_plano INT PRIMARY KEY NOT NULL,
    nome VARCHAR(10) NOT NULL
);

-- tabela administrador
CREATE TABLE ADMINISTRADOR (
    id_admin INT PRIMARY KEY NOT NULL,
    nome VARCHAR(100) NOT NULL,
    senha VARCHAR(20) NOT NULL
);

-- tabela cliente
CREATE TABLE CLIENTE (
    id_cliente INT PRIMARY KEY NOT NULL,
    nome VARCHAR(100) NOT NULL,
    senha VARCHAR(20) NOT NULL,
    id_plano INT NOT NULL,
    FOREIGN KEY (id_plano) REFERENCES PLANO(id_plano)
);

-- tabela perfil_cliente
CREATE TABLE PERFIL_CLIENTE (
    id_perfil INT PRIMARY KEY NOT NULL,
    id_cliente INT NOT NULL,
    nome_perfil VARCHAR(20) NOT NULL,
    classificacao VARCHAR(10) NOT NULL,
    FOREIGN KEY (id_cliente) REFERENCES CLIENTE(id_cliente)
);

-- tabela filme
CREATE TABLE FILME (
    id_filme INT PRIMARY KEY NOT NULL,
    titulo VARCHAR(50) NOT NULL,
    ano_lancamento INT NOT NULL,
    duracao_min INT NOT NULL,
    classificacao INT NOT NULL
);

-- tabela serie
CREATE TABLE SERIE (
    id_serie INT PRIMARY KEY NOT NULL,
    titulo VARCHAR(50) NOT NULL,
    ano_lancamento INT NOT NULL,
    temporadas INT NOT NULL,
    episodios INT NOT NULL,
    classificacao INT NOT NULL
);

-- tabela conteudo
CREATE TABLE CONTEUDO (
    id_conteudo INT PRIMARY KEY NOT NULL,
    id_filme INT UNIQUE,
    id_serie INT UNIQUE,
    FOREIGN KEY (id_filme) REFERENCES FILME(id_filme),
    FOREIGN KEY (id_serie) REFERENCES SERIE(id_serie),
    CHECK (
        (id_filme IS NOT NULL AND id_serie IS NULL)
        OR
        (id_filme IS NULL AND id_serie IS NOT NULL)
    )
);

-- tabela conteudo_assistido
CREATE TABLE CONTEUDO_ASSISTIDO (
    id_conteudoAssistido INT PRIMARY KEY NOT NULL,
    id_conteudo INT NOT NULL,
    id_perfil INT NOT NULL,
    FOREIGN KEY (id_conteudo) REFERENCES CONTEUDO(id_conteudo),
    FOREIGN KEY (id_perfil) REFERENCES PERFIL_CLIENTE(id_perfil)
);

-- tabela avaliacao
CREATE TABLE AVALIACAO (
    id_conteudoAssistido INT PRIMARY KEY NOT NULL,
    nota INT NOT NULL,
    comentario VARCHAR(100),
    FOREIGN KEY (id_conteudoAssistido)
        REFERENCES CONTEUDO_ASSISTIDO(id_conteudoAssistido)
);


-- REGISTROS

-- plano (3 tipos)
INSERT INTO PLANO (id_plano, nome) VALUES
(1, 'Basico'),
(2, 'Prata'),
(3, 'Ouro');

-- administrador
INSERT INTO ADMINISTRADOR (id_admin, nome, senha) VALUES
(1, 'Laura Medeiros', 'laura123'),
(2, 'Roberta Tobolski', 'beta123'),
(3, 'Gabriela Soares', 'gabi123'),
(4, 'Matheus Zanardi', 'matheus123'),
(5, 'Lucas Pazini', 'lucas123');

-- cliente
INSERT INTO CLIENTE (id_cliente, nome, senha, id_plano) VALUES
(1, 'Maria Rita Winck', 'rita123', 1),
(2, 'Natasha Oliveira', 'nat123', 2),
(3, 'Alanis Silva', 'alanis123', 3),
(4, 'Daniel Santos', 'dani123', 1),
(5, 'Carolina Chaves', 'carol123', 2);

-- perfil_cliente
INSERT INTO PERFIL_CLIENTE
(id_perfil, id_cliente, nome_perfil, classificacao) VALUES
(1, 1, 'Rita', 'Adulto'),
(2, 2, 'Natasha', 'Infantil'),
(3, 3, 'Alanis', 'Adulto'),
(4, 4, 'Dani', 'Infantil'),
(5, 5, 'Caca', 'Adulto');

-- filme
INSERT INTO FILME
(id_filme, titulo, ano_lancamento, duracao_min, classificacao) VALUES
(1, 'Jogos Vorazes', 2012, 142, 14),
(2, 'A Substância', 2024, 150, 18),
(3, 'Meninas Malvadas', 2004, 97, 14),
(4, 'Interestelar', 2014, 169, 10),
(5, 'Avatar', 2009, 162, 12);

-- serie
INSERT INTO SERIE
(id_serie, titulo, ano_lancamento, temporadas, episodios, classificacao) VALUES
(1, 'Stranger Things', 2016, 5, 42, 16),
(2, 'O Mentalista', 2008, 7, 151, 14),
(3, 'The Office', 2005, 9, 201, 12),
(4, 'Wandinha', 2022, 2, 16, 12),
(5, 'Friends', 1994, 10, 236, 12);

-- conteudo
INSERT INTO CONTEUDO (id_conteudo, id_filme, id_serie) VALUES
(1, 1, NULL),
(2, 2, NULL),
(3, 3, NULL),
(4, NULL, 1),
(5, NULL, 2);

-- conteudo_assistido
INSERT INTO CONTEUDO_ASSISTIDO
(id_conteudoAssistido, id_conteudo, id_perfil) VALUES
(1, 1, 1),
(2, 2, 2),
(3, 3, 3),
(4, 4, 4),
(5, 5, 5);

-- avaliacao
INSERT INTO AVALIACAO
(id_conteudoAssistido, nota, comentario) VALUES
(1, 9, 'Muito bom'),
(2, 8, 'Filme lindo'),
(3, 10, 'Adorei'),
(4, 9, 'Historia interessante'),
(5, 8, 'Efeitos incriveis');