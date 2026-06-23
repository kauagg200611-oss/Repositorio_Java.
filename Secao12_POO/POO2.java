package Secao12_POO;

public class POO2 {
    public static void main(String[] args) {
        
        //1 - Modificadores de acesso
        Funcionarios funcionario1 = new Funcionarios("Venâncio", 3000, "teste123");

        funcionario1.exibirDados(); 

        funcionario1.aumentarSalario(80);

        if(funcionario1.autenticar("teste123")){
            System.out.println("O usuário entrou no sistema.");
        }

        System.out.println(funcionario1.autenticar("teste123"));


        ProdutoIA produto1 = new ProdutoIA("Notebook", 2344, 1);

        System.out.println(produto1.valorTotalEmEstoque());
    }

    
}
