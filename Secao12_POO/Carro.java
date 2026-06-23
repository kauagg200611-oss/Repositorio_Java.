package Secao12_POO;

public class Carro {
    
    //Atributos ou propriedades
    String marca;
    String modelo;
    int ano;

    double velocidadeAtual = 0;
    boolean motorLigado = false;

    //Métodos
    void acelerar(){
        System.out.println("Estamos acelerando o carro...");
    }

    void exibirInfo(){
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }

    //Métodos

    void ligarMotor(){

        if(!motorLigado){

            motorLigado = true;
            System.out.println("Motor ligado!");
        }else{
            System.out.println("O motor já está ligado.");
        }
    }

    void aumentarVelocidade(double incremento){

        if (motorLigado){
            velocidadeAtual += incremento;
            System.out.println("Velocidade atual: " + velocidadeAtual + " km/h");
        }else{
            System.out.println("Não é possível acelerar, o motor está desligado.");
        }

    }
}
