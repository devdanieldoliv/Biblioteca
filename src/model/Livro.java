package model;

public class Livro {
    private final int id;
    private final String titulo;
    private final String autor;
    private final int anoPublicacao;
    private final int quantidadeTotal;
    private int quantidadeDisponivel;
    public Livro(int id, String titulo, String autor, int anoPublicacao, int quantidadeTotal){
        this.id = id;

        if (autor == null || autor.isBlank()){
            throw new IllegalArgumentException("Você precisa digitar um nome válido para o autor.");
        }
        this.autor = autor;

        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título inválido.");
        }
        this.titulo = titulo;

        if (anoPublicacao <= 0){
            throw new IllegalArgumentException("Você precisa digitar um ano válido");
        }
        this.anoPublicacao = anoPublicacao;

        if (quantidadeTotal <= 0){
            throw new IllegalArgumentException("A quantidade dos livros deve ser maior que zero.");
        }
        this.quantidadeTotal= quantidadeTotal;

        this.quantidadeDisponivel = quantidadeTotal;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    public int getQuantidadeTotal() {
        return quantidadeTotal;
    }

    public void emprestarExemplar(){
        if (quantidadeDisponivel > 0){
            quantidadeDisponivel--;
        }
        else {
            System.out.println("Esse livro não está disponível no momento");
        }
    }
    public void devolverExemplar(){
        if (quantidadeDisponivel < quantidadeTotal){
            quantidadeDisponivel++;
        }
    }

    public void exibirLivro(){
        System.out.println("=============================");
        System.out.println("Livro: " + getTitulo());
        System.out.println("Autor: " + getAutor());
        System.out.println("Ano de publicação: " + getAnoPublicacao());
        System.out.println("Quantidade de exemplares disponíveis: " + getQuantidadeDisponivel());
        System.out.println("ID: " + getId());
    }
}
