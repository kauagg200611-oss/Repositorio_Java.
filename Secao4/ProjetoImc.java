package Secao4;

import java.util.Scanner;
public class ProjetoImc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu peso, por favor: ");
        double peso = scanner.nextDouble();

        System.out.println("Digite sua altura, por favor, meu colega");
        double altura = scanner.nextDouble();
        
        double imc = peso / (altura * altura);
        System.out.printf("O seu IMC é: %.2f%n", imc);

        if (imc < 18.5){
            System.out.println("Você está abaixo do peso");
        }else if(imc >= 18.5 && imc <= 24.9){
            System.out.println("Você está no peso ideal");
        }else if(imc >= 25 && imc <29.9){
            System.out.println("Você está com Sobrepeso");
        }else{
            System.out.println("Você está com Obesidade");

        scanner.close();
        }
    }
}
