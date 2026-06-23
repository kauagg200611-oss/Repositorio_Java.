package Secao2;

public class Exercicio4 {
    public static void main(String[] args) {
        
        //Conversão de Long para int
        long num = 2_000_000_000L;
        int numReduzido = (int) num;

        System.out.println("Número original: " + num);
        System.out.println("Número após conversão para int: " + numReduzido);
    }
}
