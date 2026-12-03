package repository;
import model.Livro;
import java.util.ArrayList;
import java.util.List;

public class LivroRepository {
   private final List<Livro> livros = new ArrayList<>();
    private int proximoId = 1;

    public void adicionarLivro(String titulo, String autor, int anoPublicacao, int quantidadeTotal){
        Livro livro = new Livro(proximoId, titulo, autor, anoPublicacao, quantidadeTotal);
        livros.add(livro);
        proximoId++;
    }
    public void listarLivros(){
       if (livros.isEmpty()){
           System.out.println("Ainda não há nenhum livro cadastrado no momento!");
       }
       else {
           for (Livro livro : livros){
               System.out.println(livro.getTitulo() + " - " + livro.getAutor() + " | ID: " + livro.getId());
           }
       }
    }
    public Livro buscarPorId(int id) {
        for (Livro livro : livros) {
            if (livro.getId() == id) {
                return livro;
            }
        }
        throw new IllegalArgumentException("Livro não encontrado.");
    }

    public Livro removerPorId(int id) {
        Livro removido = buscarPorId(id);
        livros.remove(removido);
        return removido;
    }
    }


