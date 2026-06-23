package Secao5;

public class FuncoesBuiltIn {
    public static void main(String[] args) {
        
        //10 - Funções built-in de String
        String frase = "Java é uma linguagem de programação poderosa!";
        System.out.println(frase.length());
        System.out.println(frase.substring(0, 4));
        System.out.println(frase.toUpperCase());
        System.out.println(frase.replace("a", "@"));
        System.out.println(frase.toLowerCase());

        //11 - Funções built-in de Math

        System.out.println(Math.sqrt(26));
        System.out.println(Math.sqrt(9));
        System.out.println(Math.pow(2, 3));
        System.out.println(Math.abs(-10));
        System.out.println(Math.max(100, 1000));

        double raizQuadrada = Math.sqrt(99);
        System.out.println(raizQuadrada);
    }
}
