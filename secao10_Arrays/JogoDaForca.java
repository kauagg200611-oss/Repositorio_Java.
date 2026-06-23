package secao10_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class JogoDaForca {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        //Definir a palavra a ser adivinhada
        String palavraSecreta = "JAVA";

        char[] palavraOculta = new char[palavraSecreta.length()];

        for (int i = 0; i < palavraOculta.length; i++){
            palavraOculta[i] = '_';
        }

        System.out.println(Arrays.toString(palavraOculta));


        //Número máximo de tentaivas = 6;
        int tentativas = 6;
        boolean venceu = false;

        //loop que solicita os palpites para o usuário

        while(tentativas > 0){

            System.out.println("Palavra: " + String.valueOf(palavraOculta));
            System.out.println("Tentaitvas restantes: " + tentativas);
            System.out.println("Digite uma letra: ");

            char letra = scanner.next().toUpperCase().charAt(0);

            boolean acertou = false;

            for (int i = 0; i < palavraSecreta.length(); i++){

                if (palavraSecreta.charAt(i) == letra){
                    palavraOculta[i] = letra;
                    acertou = true;
                }

            }

            //Dedução das tentativas de forma correta:
            if(!acertou){
                System.out.println("Letra incorreta!");
            } else {
                System.out.println("Letra correta!");
            }

            System.out.println(String.valueOf(palavraOculta));

            if (String.valueOf(palavraOculta).equals(palavraSecreta)){
                venceu = true;
            }

            tentativas--;

            //Condição de vitoria ou derrota
            if (venceu) {
                System.out.println("Parabéns! Você venceu! A palavra era: " + palavraSecreta);
                break;
            }else if (tentativas == 0){
                System.out.println("Game Over! Você perdeu! A palavra era: " + palavraSecreta);
            }
        }

        scanner.close();
    }
}
