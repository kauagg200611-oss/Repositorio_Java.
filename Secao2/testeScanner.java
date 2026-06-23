package Secao2;

import java.util.Scanner;

public class testeScanner {
    public static void main(String[] args) {
        
        //1 - testando Scanner
        Scanner scanner = new Scanner(System.in);
        
        //MENSAGEM PARA O USUARIO ENTENDER O QUE PRECISA DIGITAR
        System.out.println("Digite o seu nome: ");

        //RESGATA O VALOR PELO TERMINAL
        String nome = scanner.nextLine();

        //EXIBE O VALOR
        System.out.println("Olá, " + nome + "! Bem vindo ao Java.");

        //NEXT INT
        System.out.println("Digite um número: ");

        int num1 = scanner.nextInt();

        System.out.println("Seu número escolhido foi: " + num1);

        //Problema do nextLine()
        System.out.println("Digite um número: ");

        int n = scanner.nextInt();
        scanner.nextLine(); // Consumir a quebra de linha pendente

        System.out.println("Digite uma frase: ");

        String frase = scanner.nextLine();

        System.out.println("Número: " + n);
        System.out.println("Frase: " + frase);

        //Fechamento de Scanner
        scanner.close();

    }
}
