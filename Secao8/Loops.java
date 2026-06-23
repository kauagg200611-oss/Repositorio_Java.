package Secao8;

public class Loops {
    public static void main(String[] args) {
        
        //1 - for

         // loop que vai rodar de 1 a 5

         //variavel de inicialização = i,j,k
         //condição -> determina até quando ou quantas vezes o loop vai rodar
         //incremento -> a variável vai ser incrementada ou decrementada

         for(int i = 1; i <= 5; i++){
            System.out.println("Contador: " + i);
         }

         //Mostrar cada caractere de uma String
         String palavra = "Java";

         //length em Strings da o número de letras

         //arrays e strings, a primeira posição é o 0
         for (int i = 0; i < palavra.length(); i++){
            System.out.println("Caractere: " + palavra.charAt(i));
         }

         //Contagem regresiva
         for(int i = 5; i > 0; i--){
            System.out.println("Contador: " + i);
         }

         //2 - while
         int i = 0;

         while (i <= 5){

            System.out.println("while contador: " + i);

            i++;
         }

         int valor = 0;

         while (valor != 7){

            valor = (int)(Math.random() * 10);
            System.out.println("Valor aleatório: " + valor);
         }

         //3  - do-while

         int j = 10;

         do{

            System.out.println("O valor de j é: " + j);

            j--;

         }while (j > 0);

         //4 - break

         //break pode ser utilizado com qlqr estrutura de loop

         for (int x = 0; x<= 10; x++){
            System.out.println("o valor de x é: " + x);

            if (x == 5){
                System.out.println("Parando o loop");
                break;
            }
         }

         //5 - contiue

         for(int x = 10; x > 0; x--){

            if (x % 2 == 0){
                System.out.println("Par!");
                continue;
            }

            //Quando pula, isso aq n é executado
            System.out.println("Contador: " + x);
         }

         //6 - Nested loops

         for(int m = 1; m <= 3; m++){

            System.out.println("EXTERNO");

            for(int n = 1; n <= 3; n ++){
                System.out.println(m + " x " + n + " = " + (m*n));
            }
         }

         //Padrao de estrelas
         for(int o = 1; o <= 5; o++ ){

            for(int p = 1; p <= o; p++){
                System.out.print("*");
            }

            System.out.println();
         }
    }
}
