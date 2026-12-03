# Plataforma de Streaming

Projeto Integrador — Linguagem de Programação I
IFSul - Técnico Integrado em Desenvolvimento de Sistemas

**Integrantes:**
- Laura de Medeiros Zwetsch
- Roberta Boff Tobolski
- Gabriela Almeida Soares
- Matheus Zanardi
- Lucas Pazini

## Tema

Um sistema de console para uma plataforma de streaming. O projeto cadastra e gerencia administradores, clientes, filmes e séries. Também possui consultas para buscar registros pelo nome, título ou ano de lançamento, além de listar os clientes com seus respectivos planos. Os clientes podem ter um dos três planos disponíveis: Básico, Prata ou Ouro.

## Como rodar

1. **Banco:** abra o script SQL do projeto no MySQL Workbench e execute. Ele cria o banco `PLATAFORMA`, as tabelas e os dados iniciais.
2. **Driver:** adicione o MySQL Connector/J (arquivo `.jar`) às bibliotecas do projeto.
3. **Conexão:** na classe `conexao/ConexaoBD.java`, confira o `USUARIO` e a `SENHA` e altere se necessário.
4. **Executar:** rode a classe `Main`.

### Configuração da conexão

Na classe conexao/ConexaoBD.java, configure o usuário e a senha do seu MySQL.

## Tabelas com CRUD

As quatro tabelas possuem as seguintes operações: cadastrar, listar todos, buscar por ID, alterar e excluir.

|     Tabela      |   Chave estrangeira  |        Menu         |
| --------------- | -------------------- | ------------------- |
| `ADMINISTRADOR` | —                    | 1 - Administradores |
| `CLIENTE`       | `id_plano` → `PLANO` | 2 - Clientes        |
| `FILME`         | —                    | 3 - Filmes          |
| `SERIE`         | —                    | 4 - Séries          |

No cadastro de clientes, o usuário pode escolher um dos planos Básico, Prata e Ouro.
Cada tabela possui uma classe DAO que faz as operações no banco de dados, e uma classe de menu correspondente.

## Consultas extras (menu 5 - Consultas)

O sistema possui cinco opções de busca:

| Opção |                  O que faz                  |             Onde está               |
| ----- | ------------------------------------------- | ----------------------------------- |
| 1     | Buscar administradores pelo nome            | `AdministradorDAO.buscarPorNome`    |
| 2     | Buscar clientes pelo nome                   | `ClienteDAO.buscarPorNome`          |
| 3     | Buscar filmes pelo ano de lançamento        | `FilmeDAO.buscarPorAno`             |
| 4     | Buscar séries pelo título                   | `SerieDAO.buscarPorTitulo`          |
| 5     | Listar clientes com seus respectivos planos | `ClienteDAO.listarClientesComPlano` |

## Mudanças no banco

As tabelas AVALIACAO e CONTEUDO_ASSISTIDO, que estavam no DER original, não possuem operações CRUD próprias no projeto. Porém, são utilizadas no processo de exclusão de clientes, para remover registros relacionados antes da exclusão dos perfis e do cliente.

As outras tabelas foram mantidas conforme o modelo original.

## Camadas

```text
Plataforma_PI/
├── .vscode/
│   └── settings.json
├── banco/
│   └── script_Plataforma.sql
├── conexao/
│   └── ConexaoBD.java
├── dao/
│   ├── DAO.java
│   ├── AdministradorDAO.java
│   ├── ClienteDAO.java
│   ├── FilmeDAO.java
│   └── SerieDAO.java
├── lib/
│   └── mysql-connector-j-9.5.0.jar
├── modelo/
│   ├── Administrador.java
│   ├── Cliente.java
│   ├── Conteudo.java
│   ├── Filme.java
│   ├── Perfil_cliente.java
│   ├── Plano.java
│   └── Serie.java
├── visao/
│   ├── Entrada.java
│   ├── MenuAdministrador.java
│   ├── MenuBase.java
│   ├── MenuCliente.java
│   ├── MenuConsultas.java
│   ├── MenuCRUD.java
│   ├── MenuFilme.java
│   ├── MenuPrincipal.java
│   └── MenuSerie.java
├── Main.java
└── README.md
```

- **conexao:** faz a conexão com o banco de dados.
- **modelo:** contém as classes e os atributos das entidades.
- **dao:** faz as operações no banco de dados.
- **visao:** possui os menus e a interação com o usuário.

## Tratamento de erros

- Campo obrigatório vazio: o sistema pede para preencher novamente.
- Opção inválida: mostra uma mensagem de erro.
- ID não encontrado: informa que o registro não existe.
- Exclusão de registro relacionado: o banco primeiro exclui os registros relacionados a um dado e depois realiza a sua exclusão.
- Erro de conexão: o sistema informa quando não consegue acessar o banco.
- Exclusões: o sistema pede confirmação antes de excluir um registro.

## Conceitos de Programação Orientada a Objetos

Encapsulamento: os atributos das classes são privados (private) e o acesso a eles é feito por meio de métodos getters e setters.

Herança: as classes Filme e Serie herdam da classe Conteudo, compartilhando atributos e métodos em comum: título, ano de lançamento e classificação.

Classe abstrata: a classe Conteudo é abstrata, pois representa características que são comuns aos filmes e às séries.

Polimorfismo: no MenuPrincipal, os diferentes menus são armazenados em um vetor do tipo MenuBase. Como as classes de menu herdam de MenuBase, seus objetos podem ser tratados por meio de uma referência do tipo da classe mãe.

Composição: a classe Cliente possui uma lista de objetos Perfil_cliente. Isso representa a relação entre um cliente e seus perfis, que fazem parte de sua estrutura e são excluídos quando o cliente é excluído pelo sistema.

Consultas Extras:

Consulta com JOIN: utilizada para listar os clientes junto com as informações de seus planos. O JOIN relaciona as tabelas CLIENTE e PLANO, permitindo apresentar os dados das duas tabelas em uma mesma consulta.

Consulta com WHERE: utilizada para buscar filmes por ano de lançamento. O WHERE aplica um filtro, mostrando apenas os filmes que correspondem ao ano informado.

## Interface DAO<T>

A interface genérica DAO<T> define os métodos que as classes DAO devem implementar: inserir, listar todos, buscar por ID, atualizar e excluir.

O tipo genérico T representa a classe que será utilizada em cada DAO. Por exemplo, AdministradorDAO implementa DAO<Administrador>, ClienteDAO implementa DAO<Cliente>, FilmeDAO implementa DAO<Filme> e SerieDAO implementa DAO<Serie>.

Dessa forma, todos os DAOs seguem uma estrutura padronizada para realizar as operações no banco de dados, evitando a repetição da definição dos mesmos métodos.

## Roteiro da demonstração

1. **Administradores:** cadastrar e listar um administrador.
2. **Clientes:** cadastrar um cliente, escolher um plano e listar.
3. **Filmes:** cadastrar um filme e buscar pelo ID.
4. **Séries:** alterar as informações de uma série e listar.
5. **Consultas:** demonstrar as cinco opções:
    - Buscar um administrador pelo nome.
    - Buscar um cliente pelo nome.
    - Buscar um filme pelo ano de lançamento.
    - Buscar uma série pelo título.
    - Listar clientes com seus respectivos planos.
6. **Exclusão:** excluir um registro e mostrar a confirmação antes de finalizar.
7. **Tratamento de erros:** demonstrar uma entrada inválida, digitando uma letra no lugar de um número, e uma busca por ID inexistente.
