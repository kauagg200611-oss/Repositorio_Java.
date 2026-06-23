package Secao12_POO;

public class Alunos {
    
    private String nome;
    private int matricula;
    private double notaFinal;

    public Alunos(String nome, int matricula, double notaFinal){
        this.nome = nome;
        this.matricula = matricula;
        this.notaFinal = notaFinal;
    }

    public Alunos(){
        this.nome = nome;
        this.matricula = matricula;
        this.notaFinal = notaFinal;
    }

    public void setNome(String nome){

        if(nome != null){
            this.nome = nome;
        }else{
            System.out.println("Digite algum nome, por favor!");
        }
        
    }

    public String getNome (){
        return "Nome: " + nome;
    }

    public void setMatricula(int matricula){
        this.matricula = matricula;
    }

    public String getMatricula(){
        return "Matricula: " + matricula;
    }

    public void setNotaFinal(double notaFinal){

        if (notaFinal >= 0 && notaFinal <= 101){
            this.notaFinal = notaFinal;
        }else{
            System.out.println("Digite uma nota válida!");
        }

    }

    public String getNotaFinal(){
        return "Nota Final: " + notaFinal;
    }

    public void exibirInfo(){
        System.out.println("O aluno: " + nome + " Obteve a nota final: "+ notaFinal);
    }
}
