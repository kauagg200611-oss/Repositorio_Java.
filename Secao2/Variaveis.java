package Secao2;

public class Variaveis {
    public static void main(String[] args) {

        long numeroGrande = 123456789L;
        float pi = 3.14f;
        String texto = "Olá, mundo!";
        char letra = 'A';
        int numero = 10;
        double decimal = 3.14;

        System.out.println("Número grande: " + numeroGrande);
        System.out.println("Valor de π: " + pi);
        System.out.println("Texto: " + texto);
        System.out.println("Letra: " + letra);
        System.out.println("Número: " + numero);
        System.out.println("Decimal: " + decimal);

        //Operadoeres aritmeticos
        int a = 5;
        int b = 3;
        int soma = a + b;
        int subtracao = a - b;
        int multiplicacao = a * b;
        int divisao = a / b;
        int resto = a % b;

        System.out.println("Soma: " + soma);
        System.out.println("Subtração: " + subtracao);
        System.out.println("Multiplicação: " + multiplicacao);
        System.out.println("Divisão: " + divisao);
        System.out.println("Resto: " + resto);

        //Operadoeres aritmeticos pt2

        int c = 5;
        c += 1; // a = a + 1
        System.out.println("Valor de a após a operação: " + a);

        /*  Conversão de tipos (type casting) em Java:

            Type casting (conversão de tipos) é o processo de converter um tipo de dado para outro. 
            Existem dois tipos principais de type casting em Java:
            1. Widening Casting (conversão automática): 
            Ocorre quando um tipo de dado menor é convertido para um tipo de dado maior. 
               Por exemplo, int para long, float para double, etc. Essa conversão é feita automaticamente pelo compilador.
            2. Narrowing Casting (conversão explícita):
            Ocorre quando um tipo de dado maior é convertido para um tipo de dado menor. 
               Por exemplo, double para float, long para int, etc. Essa conversão requer uma declaração explícita do programador, pois pode resultar em perda de dados ou precisão.
        */

        double numer2 = 9.42;

        int numeroInt = (int) numer2;

        System.out.println("Valor do número int:" + numer2);
        System.out.println("Valor de numeroInt: " + numeroInt);


        //CONSTANTES
        final int DIAS_DA_SEMANA = 7;

        System.out.println("Dias da semana: " + DIAS_DA_SEMANA);

        //iNVERÊNCIA DE TIPOS COM VAR

        var z = 10; // O tipo de z é inferido como int
        var nome = "João"; // O tipo de nome é inferido como String

    }
}
