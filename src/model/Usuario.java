package model;

public class Usuario {
    private final int id;
    private final String nome;
    private String email;
    private final String cpf;
    public Usuario(int id, String nome, String email, String cpf){
        this.id = id;

        if (nome == null || nome.isBlank()){
            throw  new IllegalArgumentException("Nome inválido.");
        }
        this.nome = nome;

        if (email == null || email.isBlank()){
            throw  new IllegalArgumentException("Email inválido.");
        }
        this.email = email;

        if (cpf == null || cpf.isBlank()){
            throw  new IllegalArgumentException("CPF inválido.");
        }
        this.cpf = cpf;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getCpf() {
        return cpf;
    }
    public void exibirDados(){
        System.out.println("====DADOS DO USUARIO====");
        System.out.println("ID: " + getId());
        System.out.println("Nome: " + getNome());
        System.out.println("Email: " + getEmail());
        System.out.println("CPF: " + getCpf());
    }
}
