package Secao12_POO;

public class Funcionarios {
    
    public String nome;
    protected double salario;
    private String senha;

    public Funcionarios(String nome, double salario, String senha){
        this.nome = nome;
        this.salario = salario;
        this.senha = senha;
    }

    public void exibirDados(){
        System.out.println("nome: " + nome + ", saláro: " + salario + ", Senha: " + senha);
    }

    protected void aumentarSalario(double porcentagem){
        this.salario += ((this.salario * porcentagem) / 100);
        System.out.println("O salário agora é de: " + salario); 
    }

    private boolean verificarSenha(String senha){
        return this.senha.equals(senha);
    }

    public boolean autenticar(String senha){
        return verificarSenha(senha);
    }

}
