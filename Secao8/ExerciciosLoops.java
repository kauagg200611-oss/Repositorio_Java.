package Secao8;

import java.util.Scanner;

public class ExerciciosLoops{
    public static void main(String[] args) {
        
        //Exercicio 1

        int somatorio = 0;
        for (int i = 1; i <= 100; i++){
            
            somatorio += i;

        }
            System.out.println("Soma de 1 a 100: " + somatorio);

        //Exercicio 2
        int num = 1;

        while(num <= 20){
            
            if (num % 2 == 0){
                System.out.println("Par = " + num);
            }
        
        num++;
        }

        //Exercicio 3
        //Scanner scanner = new Scanner(System.in);

        //boolean ePrimo = true;

        //System.out.println("Digite um número");
        //int numero = scanner.nextInt();

        //for(int i = 2; i < numero; i ++){
        //    if(numero % i == 0){
        //        ePrimo = false;
        //        break;
        //    }
        //}

        //if(ePrimo){
        //    System.out.println(numero + " é um número primo");
        //}else{
        //    System.out.println(numero + " não é um número primo");
        //}

        //Exercicio 4

        int opcao;
        do{

            System.out.println("Exercício 4 - Menu:");
            System.out.println("0) Refrigerante");
            System.out.println("1) Hamburguer");
            System.out.println("2) Cachorro quente");
            System.out.println("3) Sushi");
            System.out.println("4) Sair");
            
            opcao = (int)(Math.random() * 5); // Gerar um número aleatório entre 0 e 4
            System.out.println("Opção selecionada: " + opcao);
        } while (opcao != 4);

    
        //Exercício 5
        int numFatorial = 5;
        int fatorial = 1;

        for (int i = 1; i <= numFatorial; i++){
            fatorial *= i;
        }
        System.out.println("O fatorial de " + numFatorial + " é: " + fatorial);

        //Exercício 6
        int numParaContar = 10000;
        int contador1 = 0;

        while (numParaContar != 0){
            numParaContar /= 10;
            contador1++;
        }
        System.out.println("O número de dígitos é: " + contador1);
    }
}