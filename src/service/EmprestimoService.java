package service;
import model.Emprestimo;
import model.Livro;
import model.StatusEmprestimo;
import model.Usuario;
import repository.UsuarioRepository;
import repository.LivroRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmprestimoService {
    private final LivroRepository livroRepository;
    private final UsuarioRepository usuarioRepository;
    private final List<Emprestimo> emprestimos = new ArrayList<>();
    private int proximoId = 1;
     public EmprestimoService (LivroRepository livroRepository, UsuarioRepository usuarioRepository){
         this.livroRepository = livroRepository;
         this.usuarioRepository = usuarioRepository;
     }

    public Emprestimo realizarEmprestimo(int idUsuario, int idLivro){
        Usuario usuario = usuarioRepository.buscarPorId(idUsuario);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário não encontrado.");
        }
        Livro livro = livroRepository.buscarPorId(idLivro);
        if (livro == null) {
            throw new IllegalArgumentException("Livro não encontrado.");
        }

        if (livro.getQuantidadeDisponivel() == 0){
            throw new IllegalArgumentException("Este livro não está disponível no momento.");
        }

        Emprestimo emprestimo = new Emprestimo(proximoId, livro,
                usuario, LocalDate.now(), LocalDate.now().plusDays(7) );

        emprestimos.add(emprestimo);

        livro.emprestarExemplar();

        proximoId++;

        return emprestimo;
    }

    public Emprestimo registrarDevolucao(int idEmprestimo){
        for(Emprestimo emprestimo : emprestimos){
            if (emprestimo.getId() == idEmprestimo){
                if (emprestimo.getStatus() == StatusEmprestimo.DEVOLVIDO) {
                    throw new IllegalArgumentException("Este empréstimo já foi devolvido.");
                }
                    emprestimo.registrarDevolucao();
                    emprestimo.getLivro().devolverExemplar();
                    return emprestimo;
            }
        }
        throw new IllegalArgumentException("Empréstimo não encontrado.");
        }
    public void listarEmprestimos(){
         if (emprestimos.isEmpty()){
             System.out.println("Ainda não há nenhum empréstimo.");
         }
         else {
             for (Emprestimo emprestimo : emprestimos){
                 System.out.println("=================================");
                 System.out.println("Id do empréstimo: " + emprestimo.getId());
                 System.out.println("Livro emprestado: " + emprestimo.getLivro().getTitulo());
                 System.out.println("Nome do usuario: " + emprestimo.getUsuario().getNome());
                 System.out.println("Data do empréstimo: " + emprestimo.getDataEmprestimo() + " - " + "Data prevista para devolução: " + emprestimo.getDataPrevistaDevolucao());
             }
         }
    }
    public Emprestimo buscarPorId(int idEmprestimo){
         for (Emprestimo emprestimo : emprestimos){
             if (idEmprestimo == emprestimo.getId()){
                 return emprestimo;
             }
         }
        throw new IllegalArgumentException("Empréstimo não encontrado.");
    }
    }

