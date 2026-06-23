package Secao14_AvancandoEmPoo;

public class Bateria extends InstrumentoMusical{

    public Bateria(String nome){
        super(nome);
    }

    @Override
    public void tocar(){
        System.out.println("Tocando a " + nome);
    }
    
}
