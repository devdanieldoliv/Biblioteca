import model.Emprestimo;
import model.Livro;
import model.Usuario;
import repository.LivroRepository;
import repository.UsuarioRepository;
import service.EmprestimoService;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        LivroRepository livros = new LivroRepository();
        livros.adicionarLivro("Hobit", "Tolken", "123", 1990, 3);
        livros.adicionarLivro("Clean code", "Robert", "111", 2000, 2);
        livros.adicionarLivro("Noites brancas", "dostoievks", "222", 1890, 2);
        livros.removerPorId(2);
        livros.adicionarLivro("Notas ", "Outro", "000", 2000, 1);

        livros.listarLivros();





    }
}