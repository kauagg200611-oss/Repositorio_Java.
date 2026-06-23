package Secao14_AvancandoEmPoo;

public class Cachorro extends Animal{
    
    // é obrigato a usar as propriedades da classe pai - super
    public Cachorro(String nome){
        super(nome);
    } 

    public void latir(){
        System.out.println(nome + "está latindo!");
    }

}
