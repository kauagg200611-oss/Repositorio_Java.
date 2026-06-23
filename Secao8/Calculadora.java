package Secao8;
import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Resgatando números e operação
        System.out.println("Digite um número: ");
        double num1 = scanner.nextDouble();

        System.out.println("Digite outro número: ");
        double num2 = scanner.nextDouble();

        System.out.println("Escolha uma operação: +, -, *, /");

        char operacao = scanner.next().charAt(0);

        //Realizando calculo
        double resultado = 0;

        switch (operacao) {
            case '+':
                resultado = adicao(num1, num2);
                break;
            case '-':
                resultado = subtracao(num1, num2);
                break;
            case '*':
                resultado = multiplicacao(num1, num2);
                break;
            case '/':
                resultado = divisao(num1, num2);
        
            if (num2 != 0){
                divisao(num1 , num2);
            }else{
                System.out.println("Operação por 0 não permitido !");
                scanner.close();
                return;
            }
            break;

            default:
                System.out.println("operação inválida !!");
                scanner.close();
                return;
        }

        //Exibição do resultado !!
        System.out.println("O resultado da operação é: " + resultado);
    }
    public static double adicao( double num1, double num2){
        return num1 + num2;
    }
    public static double subtracao( double num1, double num2){
        return num1 - num2;
    }
    public static double multiplicacao( double num1, double num2){
        return num1 * num2;
    }
    public static double divisao( double num1, double num2){
        return num1 / num2;
    }
}
