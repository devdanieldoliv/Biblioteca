package repository;
import model.Livro;
import java.util.ArrayList;
import java.util.List;

public class LivroRepository {
   private final List<Livro> livros = new ArrayList<>();
    private int proximoId = 1;

    public void adicionarLivro(String titulo, String autor, String isbn, int anoPublicacao, int quantidadeTotal){
        Livro livro = new Livro(proximoId, titulo, autor, isbn, anoPublicacao, quantidadeTotal);
        livros.add(livro);
        proximoId++;
    }
    public void listarLivros(){
       if (livros.isEmpty()){
           System.out.println("Erro, lista vazia");
       }
       else {
           for (Livro livro : livros){
               System.out.println(livro.getTitulo() + " - " + livro.getAutor() + " | ID: " + livro.getId());
           }
       }
    }
    public Livro buscarPorId(int id){
        for (Livro livro : livros) {
            if(livro.getId() == id){
                return livro;
            }
        }
            return null;
    }
public Livro removerPorId(int id){
      Livro removido = buscarPorId(id);
      if (removido != null){
          livros.remove(removido);
          return removido;
      }
      return null;
}
    }


