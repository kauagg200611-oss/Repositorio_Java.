package Secao14_AvancandoEmPoo;

public class Carro {
    
    private String marca;
    private String modelo;
    private Motor motor;

    public Carro(String marca, String modelo, Motor motor) {
        this.marca = marca;
        this.modelo = modelo;
        // Propriedade de object composition
        this.motor = motor;
    }

    public void exibirInfo(){
        System.out.println("Marca do carro: " + marca + ", Modelo: " + modelo);
        motor.exibirInfo();
    }

}
