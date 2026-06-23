package Secao12_POO;

public class LIvroBiblioteca {
    
    private String titulo;
    private String autor;
    private boolean disponivel;

    public LIvroBiblioteca (String titulo, String autor, boolean disponivel){
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }

    public void pegarEmprestado(String titulo){

        if(disponivel){
            disponivel = false;
            System.out.println("Você pegou emprestado o livro: " + titulo);
        }else{
            System.out.println("O livro não está disponivel.");
        }
        
    }

    public void devolver(String titulo){

        if(!disponivel){
            disponivel = true;
            System.out.println("Você devolveu o livro: " + titulo);
        }else{
            System.out.println("O livro "+ titulo + " já está disponivel.");
        }
        
    }

    public void setLivro(String titulo){

        if (titulo != null && !titulo.isEmpty()){
            this.titulo = titulo;
        }else{
            System.out.println("Título inválido.");
        }

    }

    public boolean estaDisponivel(){
        return disponivel;
    }

    public String getTitulo(){
        return titulo;
    }

}
