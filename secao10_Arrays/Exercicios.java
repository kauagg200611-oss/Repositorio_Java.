package secao10_Arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class Exercicios {
    public static void main(String[] args) {
        
        //Exercicio 1

        int[] arrayOriginal = {1, 2, 3, 4, 5};
        int[] arrayInvertido = new int [arrayOriginal.length];
        
        for (int i = 0; i < arrayOriginal.length; i++){

            arrayInvertido[i] = arrayOriginal [arrayOriginal.length - 1 - i];
        }

        System.out.println(Arrays.toString(arrayOriginal));
        System.out.println(Arrays.toString(arrayInvertido));


        //Exercicio 2

        int[] arrayInteiros = { 1, 2, 2, 3, 4, 5, 5, 5, 6, 7, 8, 8, 9 };

        int maisFrequente = arrayInteiros[0];
        
        int maxContagem = 1;

        for (int i = 0; i < arrayInteiros.length; i++){

            int contagem = 0;

            for (int j = 0; j < arrayInteiros.length; j++){
                if (arrayInteiros[j] == arrayInteiros[i]){
                    contagem++;
                }
            }

            if (contagem > maxContagem){
                maxContagem = contagem;
                maisFrequente = arrayInteiros[i];
            }
        }

        System.out.println("O número mais frequente é: " + maisFrequente);


        //Exercicio 3

        int [][] matrizComposta = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int [][] matrizTransposta = new int[matrizComposta[0].length][matrizComposta.length];

        for (int[] linha : matrizComposta){
            System.out.println(Arrays.toString(linha));
        }

        for (int i = 0; i < matrizComposta.length; i ++){
            for (int j = 0; j < matrizComposta[0].length; j++){
                matrizTransposta[j][i] = matrizComposta[i][j];
            }
        }

        for (int[] linha : matrizComposta){
            System.out.println(Arrays.toString(linha));
        }    

        //Exercicio 4

        int[] arrayComNegativos = {1, -2, 3, 4, -5};

        System.out.println(Arrays.toString(arrayComNegativos));

        for (int i = 0; i < arrayComNegativos.length; i++){
            if (arrayComNegativos[i] < 0){
                arrayComNegativos[i] = 0;
            };
        }

        System.out.println(Arrays.toString(arrayComNegativos));


        //Exercicio 5

        int [] arrayErrado = {1, 2, 2, 3, 3, 4, 5};

        System.out.println(Arrays.toString(arrayErrado));
        
        ArrayList<Integer> arraySemDuplicada = new ArrayList<>();

        for (int numero : arrayErrado){

            if (!arraySemDuplicada.contains(numero)){
                arraySemDuplicada.add(numero);
            }
        }

        System.out.println(arraySemDuplicada);
    }
}