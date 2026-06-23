package Secao12_POO;

public class POO {
    public static void main(String[] args) {
        
    //1 -- Criar classe
    //Criação do Carro.java

    //2 -- Criar objetos

    //ACESSAR PRPS E MÉTODOS
    //NOMEOBJETO.PROP E NOMEOBJETO.METODO()
    Carro fusca = new Carro();

    fusca.marca = "Volkswagen";
    fusca.modelo = "fusca";
    fusca.ano = 1964;

    fusca.ligarMotor();
    fusca.aumentarVelocidade(10.0);

    fusca.acelerar();
    fusca.exibirInfo();

    //4 -- Criando propriedades
    Pessoa joao = new Pessoa();

    joao.setNome("João");
    joao.setIdade(19);

    System.out.println("Nome da pessoa: " + joao.getNome());
    System.out.println("Idade da pessoa: " + joao.getIdade());

    //5 = SETTERs
    ContaBancaria contaDaAna = new ContaBancaria();

    contaDaAna.setTitular("Ana");
    contaDaAna.setCPF("89786456789");
    contaDaAna.setSaldo(12345);
    System.out.println(contaDaAna.informacoes());

    //6 - Lógica em Get e Set

    Produto camisa = new Produto();

    camisa.setNome("Camisa regata");

    System.out.println(camisa.getNome());

    camisa.setPreco(150);
    
    System.out.println(camisa.getPreco());

    //7 - Método dentro de método
    System.out.println(camisa.getInfo());

    camisa.aplicarDesconto(10);

    //8 - Construtores

    Livro meuLivro = new Livro("O pequeno príncipe", "James Bonde", 89.99);

    System.out.println(meuLivro.exibirLivroInfo());

    Livro meuLivro2 = new Livro();
    System.out.println(meuLivro2.exibirLivroInfo());
    }        
}
