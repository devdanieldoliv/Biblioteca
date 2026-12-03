package repository;
import model.Livro;
import model.Usuario;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {
    private final List<Usuario> usuarios = new ArrayList<>();
    private int proximoId = 1;
    public void adicionarUsuario(String nome, String email, String cpf){
        Usuario usuario = new Usuario(proximoId, nome, email, cpf);
        usuarios.add(usuario);
        proximoId++;
    }
    public void listarUsuarios(){
        if (usuarios.isEmpty()){
            System.out.println("Ainda não há usuários cadastrados no momento.");
        }
        else {
            for (Usuario usuario : usuarios){
                System.out.println(usuario.getId() + " - " + usuario.getNome());
            }
        }
    }
    public Usuario buscarPorId(int id){
        for (Usuario usuario : usuarios) {
            if(usuario.getId() == id){
                return usuario;
            }
        }
        throw new IllegalArgumentException("Usuário não encontrado.");
    }
    public Usuario removerPorId(int id){
        Usuario removido = buscarPorId(id);
        usuarios.remove(removido);
       return removido;
    }
}
