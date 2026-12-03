import model.Emprestimo;
import model.Livro;
import model.Usuario;
import repository.LivroRepository;
import repository.UsuarioRepository;
import service.EmprestimoService;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int opcao = -1;
        int idUser, idLivro, idEmprestimo;

        LivroRepository livroRepository = new LivroRepository();
        UsuarioRepository usuarioRepository = new UsuarioRepository();
        EmprestimoService emprestimoService = new EmprestimoService(livroRepository, usuarioRepository);

        while (opcao != 0) {
            System.out.println("SISTEMA DE BIBLIOTECA");
            System.out.println("=============================");
            System.out.println("1. Cadastrar livro");
            System.out.println("2. Listar livros");
            System.out.println("3. Buscar livro");
            System.out.println("4. Remover livro");
            System.out.println("5. Cadastrar usuário");
            System.out.println("6. Listar usuários");
            System.out.println("7. Buscar usuário");
            System.out.println("8. Realizar empréstimo");
            System.out.println("9. Listar empréstimos");
            System.out.println("10. Registrar devolução");
            System.out.println("0. Sair");
            System.out.println("=============================");
            System.out.print("Entre com uma opção: ");

            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    sc.nextLine();

                        System.out.print("Digite o titulo do livro: ");
                        String titulo = sc.nextLine();

                        System.out.print("Digite o autor do livro: ");
                        String autor = sc.nextLine();

                        System.out.print("Digite o ano de publicação do livro: ");
                        int anoPublicacao = sc.nextInt();

                        System.out.print("Digite a quantidade total desse livro: ");
                        int quantidade = sc.nextInt();

                        try{
                        livroRepository.adicionarLivro(titulo, autor, anoPublicacao, quantidade);

                        System.out.println("Livro cadastrado com sucesso!");
                    }
                    catch (IllegalArgumentException e) {
                        System.out.println("Erro ao cadastrar livro: " + e.getMessage());
                    }
                    break;
                case 2:
                    livroRepository.listarLivros();
                    break;
                case 3:
                    sc.nextLine();

                    System.out.print("Digite o ID do livro que você deseja buscar: ");
                    idLivro = sc.nextInt();

                    try {
                        Livro livro = livroRepository.buscarPorId(idLivro);
                        livro.exibirLivro();
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }

                    break;
                case 4:
                    sc.nextLine();

                        System.out.print("Digite o ID do livro que você deseja remover: ");
                        idLivro = sc.nextInt();

                        try {
                        livroRepository.removerPorId(idLivro);

                        System.out.println("Livro removido com sucesso.");
                    }catch (IllegalArgumentException e){
                        System.out.println("Erro ao remover livro: " + e.getMessage());
                    }
                    break;
                case 5:
                    sc.nextLine();

                        System.out.print("Digite o nome do usuário: ");
                        String nome = sc.nextLine();

                        System.out.print("Digite o email do usuário: ");
                        String email = sc.nextLine();

                        System.out.print("Digite o CPF do usuário: ");
                        String cpf = sc.nextLine();

                        try {
                        usuarioRepository.adicionarUsuario(nome, email, cpf);

                        System.out.println("Usuário cadastrado com sucesso!");
                    }
                    catch (IllegalArgumentException e) {
                        System.out.println("Erro ao cadastrar usuário: " + e.getMessage());
                    }

                    break;
                case 6:
                    usuarioRepository.listarUsuarios();
                    break;
                case 7:
                    sc.nextLine();

                    System.out.print("Digite o ID do usuário que você deseja buscar: ");
                    idUser = sc.nextInt();

                    try {
                        Usuario usuario = usuarioRepository.buscarPorId(idUser);
                        usuario.exibirDados();
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 8:
                    sc.nextLine();

                    System.out.print("Digite o ID do usuário: ");
                    idUser = sc.nextInt();

                    System.out.print("Digite o ID do livro: ");
                    idLivro = sc.nextInt();

                    try {
                        emprestimoService.realizarEmprestimo(idUser, idLivro);
                        System.out.println("Empréstimo realizado com sucesso!");
                    }catch (IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 9:
                    emprestimoService.listarEmprestimos();
                    break;
                case 10:
                    sc.nextLine();

                    System.out.print("Digite o ID do empréstimo: ");
                    idEmprestimo = sc.nextInt();

                    try {
                        emprestimoService.registrarDevolucao(idEmprestimo);
                        System.out.println("Devolução efetuada com sucesso!");
                    }catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

            System.out.println();
        }

        sc.close();
    }
}