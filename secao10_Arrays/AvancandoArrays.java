package secao10_Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class AvancandoArrays {
    public static void main(String[] args) {
        
        //1 - Ordenação

        //Ordenalção Array de inteiros

        int[] numbers = {5, 7, 2, 1, 3, 6, 4, 8, 9, 0};

        //Modifica o array original
        Arrays.sort(numbers);

        System.out.println(Arrays.toString(numbers));

        //Ordenação com Comparator
        String[] names = {"Maria", "João", "Ana", "Carlos", "Beatriz"};

        Arrays.sort(names, Comparator.reverseOrder());

        System.out.println(Arrays.toString(names));

        //2 - Manipulação avançada

        int [] values = {1, 2, 3, 4, 5};

        //Fazer a soma dos elementos do array utilizando Streams

        int sum = Arrays.stream(values).sum();

        System.out.println(sum);


        // Arrays dinamicos
        ArrayList<String> frutas = new ArrayList<>();

        frutas.add("Maçã");
        frutas.add("Banana");

          System.out.println(frutas);

          for (String fruta : frutas){
              System.out.println(fruta);
          }

        frutas.remove("Banana");

        System.out.println(frutas);

        frutas.remove(0);

        System.out.println(frutas);

        frutas.add("Laranja");

        String frutaEspecifica = frutas.get(0);

        System.out.println(frutaEspecifica);
    }
}
