package Secao5;

import java.util.Arrays;
import java.util.List;

public class FuncoesC {
    public static void main(String[] args) {
        
        //12 - Função Recursiva
        int soma = somaRecursiva(8 );
        System.out.println(soma);

        //13 - Sobrecarga de função
        System.out.println(soma(345, 6789));
        System.out.println(soma(345, 783, 980));
        System.out.println(soma(3.5, 23.5));

        //14 - Função anônima (lambda)
        Runnable tarefa = () -> System.out.println("Minha função anônima!");
        tarefa.run();

        List<String> nomes = Arrays.asList("Kauã", "Maria", "João");

        nomes.forEach(nome -> System.out.println(nome)); //forEach é um método simplificado para o for Loop
    }

    public static int somaRecursiva (int n){

        if (n == 1){
            return 1;
        }else{
            return n + somaRecursiva(n - 1);
        }
    }

    public static int soma(int a, int b){
        return a + b;
    }

    public static int soma(int a, int b, int c){
        return a + b + c;
    }

    public static double soma(double a, double b){
        return a + b;
    }

    
}
