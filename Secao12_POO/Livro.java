package Secao12_POO;

public class Livro {
    
    private String titulo;
    private String autor;
    private double preco;

    //fallback
    public Livro(){
        this.titulo = "o diario de um banana";
        this.autor = "Nicola Tesla";
        this.preco = 89.90;

    }

    //override
    public Livro (String titulo, String autor, double preco){
        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;    
    }

    public String exibirLivroInfo(){
        return "Título: " + titulo + ", Autor: " + autor + ", preco: " + preco;
        
    }

}
