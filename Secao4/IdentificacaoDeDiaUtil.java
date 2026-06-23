//Exercicio 1:

package Secao4;

import java.util.Scanner;
public class IdentificacaoDeDiaUtil {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número de 1 a 7: ");
        int num = scanner.nextInt();

        switch (num){
            case 1:
            case 7:
                System.out.println("Final de Semana");
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                System.out.println("Dia da Semana");
                break;
            default:
                System.out.println("DIGITE UM NÚMERO DE 1 A 7");
            break;
        }
    }
}

//Exercicio 2:


        System.out.println("Insira o preço do produto: ");
        double preco = scanner.nextDouble();

        //Comparação
        if (preco < 50){
            System.out.println("Barato");
        }else if (preco >= 50 && preco <= 100){
            System.out.println("Médio");
        }else{
            System.out.println("Caro");
        }

        scanner.close();
    }
}

//Exercicio 3:

//Pedindo os dados aos usuários
        System.out.println("Usuário: ");
        String usuario = scanner.nextLine();

        System.out.println("Senha: ");
        int senha = scanner.nextInt();

        //Comparação
        if (usuario.equalsIgnoreCase("admin") && senha == 1234){
            System.out.println("Acesso permitido");
        }else{
            System.out.println("Acesso negado");
        }

        scanner.close();

//Exercicio 4:

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int num = scanner.nextInt();

        String resultado = "";

        if (num % 2 == 0){
            resultado = "Par";
        }else{
            resultado = "Ímpar";
        }
        System.out.println("O resultado é: " + resultado);
    }
}

//Exercicio 5:

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int num = scanner.nextInt();

        if (num >= 10 && num <= 20){
            System.out.println("Dentro do intervalo");
        }else{
            System.out.println("Fora do intervalo");
        }
    }

//Exercicio 6:

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite uma letra: ");
        char letra = scanner.next().toLowerCase().charAt(0);

        switch (letra){
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("Vogal");
                break;
            default:
                System.out.println("Consoante");
        }
    }
