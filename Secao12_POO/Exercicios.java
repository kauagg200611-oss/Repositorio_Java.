package Secao12_POO;

public class Exercicios {
    public static void main(String[] args) {
        

        //Exercício 1
        Celular meuCelular = new Celular("Iphone", "Iphone 14", 100);

        System.out.println(meuCelular.ligar());

        meuCelular.usarCelular(30);

        //Exercício 2
        Alunos aluno1 = new Alunos();

        aluno1.setNome("Jhony");
        System.out.println(aluno1.getNome());

        aluno1.setMatricula(1);
        System.out.println(aluno1.getMatricula());

        aluno1.setNotaFinal(67);
        System.out.println(aluno1.getNotaFinal());

        aluno1.exibirInfo();

        //Exercício 3

        ContaCorrente conta1 = new ContaCorrente("Kauã", 200, 100);

        conta1.depositar(60);
        conta1.sacar(50);
        conta1.depositar(450);

        conta1.exibirSaldo();

        //Exercicio 4

        ProdutosEletronicos microondas = new ProdutosEletronicos("Micro-Ondas", 500, 12);

        microondas.aplicarDesconto(20);
        microondas.exibirInfo();

        //Exercicio 5

        LIvroBiblioteca livro1 = new LIvroBiblioteca("Java", "Eu", true);

        livro1.estaDisponivel();

        livro1.pegarEmprestado("Java");

        livro1.estaDisponivel();

        livro1.devolver("Java");

        livro1.estaDisponivel();
    }
}
