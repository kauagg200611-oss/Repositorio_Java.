package Secao13_Loteira;

import java.util.Random;
import java.util.Arrays;

public class Bilhete {
    
    private int[] numerosEscolhidos;
    private int[] resultadoDoSorteio;

    public Bilhete(int[] numeroEscolhidos){
        this.numerosEscolhidos = numeroEscolhidos;
    }

    //Método para realizar o sorteio

    public void realizarSorteio(){

        Random random = new Random();

        resultadoDoSorteio = new int[6];

        for (int i = 0; i < resultadoDoSorteio.length; i ++){

            resultadoDoSorteio[i] = random.nextInt(60) + 1;
        }

        Arrays.sort(resultadoDoSorteio);
    }

    //Método para contar quantos números o jogador acertou
    public int contarAcerto(){

        int acertos = 0;

        for(int numerosEscolhidos : numerosEscolhidos){
            for(int numeroSorteado : resultadoDoSorteio){
                if(numerosEscolhidos == numeroSorteado){
                    acertos++;
                }
            }
        }

        return acertos;
    }

    //Exibir os resultados
    public void exibirResultado(){
        System.out.println("Números escolhidos: " + Arrays.toString(numerosEscolhidos));
        System.out.println("Números sorteados: " + Arrays.toString(resultadoDoSorteio));

        int acertos = contarAcerto();

        System.out.println("Você acertou: " + acertos + " Números.");
        System.out.println(" ");
    }
}
