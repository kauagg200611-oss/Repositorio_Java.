package Secao5;
import java.util.Scanner;

public class ConversorDeTemperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Você quer a temperatura de Celsius ou de Fahrenheit: ");
        String resposta = scanner.nextLine();
        
        if (resposta.equals("Celsius")){
            System.out.println("Quantos graus Celsius você quer converter: ");
            double celsius = scanner.nextDouble();
            System.out.println("De " + celsius + " C para "+ celsiusParaFahrenheint(celsius) + " F" );
        }else if(resposta.equals("Fahrenheit")){
            System.out.println("Quantos graus de Farenheit você quer converter: ");
            double fahrenheit = scanner.nextDouble();
            System.out.println("De " + fahrenheit + " F para " + fahrenheitParaCelsius(fahrenheit) + " C ");
        }
        scanner.close();
    }

    public static double celsiusParaFahrenheint(double celsius){
        return (celsius * 9/5) + 32;
    }

    public static double fahrenheitParaCelsius (double fahrenheit){
        return (fahrenheit -32) *5/9;
    }
}
