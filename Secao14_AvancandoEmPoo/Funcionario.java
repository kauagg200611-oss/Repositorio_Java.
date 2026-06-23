package Secao14_AvancandoEmPoo;

public class Funcionario {

    protected String nome;
    protected double salario;

    public Funcionario(String nome, double salario){
        this.nome = nome;
        this.salario = salario;
    }

    public void exibirDetalhes(){
        System.out.println("Nome do funcionário: " + nome + ", salário: " + salario);
    }

    public double calcularBonus(){
        return salario * .1;
    }
    
}
