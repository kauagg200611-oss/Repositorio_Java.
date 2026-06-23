package Secao12_POO;

public class Celular {
    
    private String marca;
    private String modelo;
    private int bateria = 100;


    public Celular(String marca, String modelo, int bateria){
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
    }

    public String ligar (){
        return "Ligando celular";
    }

    public void desligar(){
        System.out.println("Volte sempre! Desligando!");
    }

    public void usarCelular(int tempo){
        bateria -= tempo;

        if(bateria < 0){
            bateria = 0;
        }

        System.out.println("Bateria atual: " + bateria + "%");

    } 
}
