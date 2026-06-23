package Secao14_AvancandoEmPoo;

public class POO {
    public static void main(String[] args) {

        //1 - Object composition
        Motor V8 = new Motor("V8", 450);

        Carro carro1 = new Carro("Ford", "Mustang", V8);

        carro1.exibirInfo();

        //2 - Herança
        Cachorro fred = new Cachorro("Fred");

        fred.latir();
        fred.emitirSom();

        Animal tubarao = new Animal("TUTU");

        tubarao.emitirSom();

        //a subclasse tem acesso a tudo da classe superclasse
        //e a superclasse NAO tem acesso a classe filha.

        //3 - Override
        Quadrado q1 = new Quadrado(35);
        Circulo c1 = new Circulo(5);

        System.out.println(q1.calcularArea());
        System.out.println(c1.calcularArea());

        //4 - Super

        Funcionario funcionario = new Funcionario("Teodoro", 2500);

        Gerente gerente = new Gerente("Marcos", 5000, 1000);

        funcionario.exibirDetalhes();

        gerente.exibirDetalhes();

        System.out.println(funcionario.calcularBonus());

        System.out.println(gerente.calcularBonus());

        //5 - Classe abstrata
        InstrumentoMusical violao = new Violao("Violão");
        InstrumentoMusical bateria = new Bateria("Bateria");

        violao.exibirDetalhes();
        bateria.exibirDetalhes();

        violao.tocar();
        bateria.tocar();
    }
}
