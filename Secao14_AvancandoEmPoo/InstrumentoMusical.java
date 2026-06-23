package Secao14_AvancandoEmPoo;

abstract class InstrumentoMusical {
    
    protected String nome;

    public InstrumentoMusical(String nome){
        this.nome = nome;
    }

    //abstrado: tem que ser implementado na subclasse
    public abstract void tocar();

    //Concreto: pode ser herdado;
    public void exibirDetalhes(){
        System.out.println("Instrumento: " + nome);
    }
}
