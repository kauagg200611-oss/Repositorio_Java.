package secao10_Arrays;
import java.util.Arrays;

public class Listas {
    public static void main(String[] args) {
        
        //1 - Sintaxe
        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8};

        // {ELEM1, ELEM2, ELEM3, ELEM4 ....}

        System.out.println("Acessando primeiro elemento: " + numeros[0]);

        //Tamanho fixo, só que vazio
        String[] frutas = new String[3];

        //0, 1, 2 => add elementos
        //3 => nao tenho

        frutas[0] = "Maçã";
        frutas[1] = "Banana";
        frutas[2] = "Mamão";

        System.out.println(frutas[2]);

        //2 - Loops em arrays;

        //somar todos os elementos de uma array
        //acessar os elementos e condensar a soma deles em uma var
        int soma = 0;

        for (int i = 0; i < numeros.length; i++){

            //i > 0; i > 1; i > 2....
            // numeros [i] = numeros [0] => 1
            soma += numeros[i];
        }
        System.out.println("Soma dos elementos: " + soma);

        //for each
        //nomear o item => Array
        //Pessoas => Pessoa
        //Frutas => Fruta
        for(String fruta : frutas){
            System.out.println("A fruta da vez é: " + fruta);
        }
    
        // econtrar o maior valor de um array
        int[] valores = {10, 25, 8, 22, 1};

        int maiorValor = valores[0];

        int j = 0;

        while (j < valores.length){

            if(valores[j] > maiorValor){
                maiorValor = valores[j];
            }

            j++;
        }
        System.out.println(maiorValor);


        //3 - for each
        for (int numero : numeros){
            System.out.println("o número é: " + numero);
        }

        //Verificar se valor esta presente em array
        char[] letras = {'a', 'e', 'i', 'o', 'u'};

        char letraProcurada = 'i';

        for(char letra : letras){

            if ( letra == letraProcurada){
                System.out.println("encontramos a letra: " + letra);
            }
        }

        //Exibindo valotes maiores que um determinado valor
        int[] nums = {12, 6, 18, 24, 48, 5};

        int limite = 10;

        for (int i = 0; i < nums.length; i ++){

            if (nums[i] > limite ){
                System.out.println("Número maior encontrado: " + nums[i]);
            }
        }

        // 5 - Atualizar valores
        for(int i = 0; i < numeros.length; i++){

            numeros [i] *= 2;

        }
        for (int numero: numeros){
            System.out.println("Numero dobrado: " + numero);
        }

        // Modificando o array de frutas
        for(int i = 0; i < frutas.length; i++){

            if(frutas[i].equals("Maçã")){
                frutas[i] = "Abacate";
            }
        }
        System.out.println(frutas[0]);


        //6 - Método toString

        String dadosNumericos = Arrays.toString(numeros);

        System.out.println(dadosNumericos);
        System.out.println(numeros);

        String dadosFrutas = Arrays.toString(frutas);

        System.out.println(dadosFrutas);


        //7 - Adicionando novos itens a arrays

        //ex1: Criando um novo array maior e ecopiando os elementos

        int[] novoArray = new int[numeros.length + 1];

        for(int i = 0; i < numeros.length; i++){
            novoArray[i] = numeros[i];
        }
        System.out.println(Arrays.toString(novoArray));

        novoArray[novoArray.length - 1] = 8;

        System.out.println(Arrays.toString(novoArray));

        //ex2: utilizando o arraycopy para copiar os elementos.

        String [] novoFrutas = new String[frutas.length + 1];

        System.arraycopy(frutas, 0, novoFrutas, 0, frutas.length);

        novoFrutas [novoFrutas.length - 1] = "Limão";

        System.out.println(Arrays.toString(novoFrutas));

        //ex3: Utilizando ArrayList

        java.util.ArrayList<String> listaFrutas = new java.util.ArrayList<>(Arrays.asList("Maçã", "Banana", "Mamão"));
        listaFrutas.add("Limão");
        System.out.println(listaFrutas);

        //8 - Rereference trap

        int[] arrayOriginal = {1, 2, 3};
        //Programou bastante coisa
        int[] arrayCopia = arrayOriginal;

        arrayCopia[0] = 10;

        System.out.println(Arrays.toString(arrayOriginal));
        System.out.println(Arrays.toString(arrayCopia));


        //Como evitar
        int[] arrayClone = arrayOriginal.clone();
        arrayClone[0] = 20;

        System.out.println(Arrays.toString(arrayOriginal));
        System.out.println(Arrays.toString(arrayClone));

        //9 - Arrays 2D

        
    }
}
