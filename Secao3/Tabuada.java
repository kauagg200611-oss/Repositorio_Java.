//Projeto tabuada
//Receber um número pelo scanner, exibir a tabuada do mesmo

package Secao3;

import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um numero para exibir a tabuada dele: ");
        int numero1 = scanner.nextInt();

        System.out.println("Tabuada do " + numero1 + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero1 + " x " + i + " = " + (numero1 * i));

            scanner.close();
        }
    }
}
