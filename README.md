📚 Sistema de Gerenciamento de Biblioteca

Projeto desenvolvido em Java com o objetivo de aplicar conceitos de Programação Orientada a Objetos (POO) na construção de um sistema de gerenciamento de biblioteca via terminal.

A aplicação permite cadastrar e gerenciar livros e usuários, realizar empréstimos e registrar devoluções, utilizando uma estrutura organizada em modelos, repositórios e serviços.

Funcionalidades:

Gerenciamento de livros:
- Cadastrar livros.
- Listar livros cadastrados.
- Buscar livros pelo ID.
- Remover livros.
- Controlar a quantidade total e disponível de exemplares.

Gerenciamento de usuários:
- Cadastrar usuários.
- Listar usuários cadastrados.
- Buscar usuários pelo ID.

Gerenciamento de empréstimos:
- Realizar empréstimos de livros.
- Associar empréstimos a usuários e livros.
- Controlar a disponibilidade dos exemplares.
- Definir automaticamente a data de devolução prevista.
- Listar empréstimos realizados.
- Registrar devoluções.
- Impedir devoluções duplicadas.

Tecnologias utilizadas:
- Java — linguagem principal.
- Java Collections Framework — utilização de `List` e `ArrayList` para armazenamento dos dados em memória.
- Java Time API — utilização de `LocalDate` para manipulação de datas.
- Git e GitHub — versionamento e acompanhamento do desenvolvimento.

Estrutura do projeto:

O projeto foi organizado separando as responsabilidades em diferentes classes e pacotes:

src/
├── model/
│   ├── Livro.java
│   ├── Usuario.java
│   ├── Emprestimo.java
│   └── StatusEmprestimo.java
│
├── repository/
│   ├── LivroRepository.java
│   └── UsuarioRepository.java
│
├── service/
│   └── EmprestimoService.java
│
└── Main.java
