package Secao5;

public class ExerciciosFuncao {
    public static void main(String[] args) {
        
        //1 - FUNÇÃO PARA CONVERTER TEMPERATURA
        System.out.println(converterTemperatura(20));

        //2 - Função para calcular o fatorial de um número
        System.out.println(calcularFatorial(5));

        //3 - Calcular a paridade de um número
        System.out.println(calcularParidade(3));

        //4 - Calcular Nota com switch
        System.out.println(calculaNota(8));

        //5 - Verificar idade com System.exit
        //verificarIdade(17);
        verificarIdade(22);

    }
    public static double converterTemperatura (double celsius){
            return (celsius * 1.8) + 32;
        }
    public static double calcularFatorial (double num1){
        for (double i = num1 - 1; i > 0; i--){
            num1 *= i;
        }
        return num1;
    }
    public static String calcularParidade(int n){
        if (n % 2 == 0){
            return "Esse número é par";
        } else {
            return "Esse número é ímpar";
        }
    }
    public static String calculaNota(int nota){

        //VALIDAÇÃO DE NOTA
        if (nota <0 || nota >10){
            return "Nota inválida";
        }

        switch(nota){
            case 9:
                return "A";
            case 8:
                return "B";
            case 7:
                return "C";
            case 6:
                return "D";
            default:
                return "F";
        }
    }
    public static void verificarIdade(int idade){
        if (idade < 18){
            System.out.println("Acesso negado");
            System.exit(0);
        }else{
            System.out.println("Bem vindo !");
        }
    }
    public static int encontrarMaior (int[] numeros){
        int maior = numeros[0];
        for (int i = 1; i < numeros.length; i++){
            if (numeros[i] > maior){
                maior = numeros[i];
            }
        }
        return maior;
    }
    
}
