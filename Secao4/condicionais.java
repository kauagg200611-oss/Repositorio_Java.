package Secao4;

public class condicionais {
    public static void main(String[] args) {
        
        // Comparação de Strings

        String str1 = "Olá";
        String str2 = new String("Olá");

        System.out.println(str1);
        System.out.println(str2);

        System.out.println(str1.equals(str2));
        System.out.println(str1 == str2);

        System.out.println(str1.equalsIgnoreCase(str2));
        

        // if

        int numero = 10;

        //Baseado em uma comparação, eu verifico algo
        if (numero > 5) {
            System.out.println("O número é maior que 5");
        }

        /*ele fez também a parte do else e a do else if,
        mas eu não acho necessário colocar aqui,
        porque eu já estudei bastante isso.
        */

        // AND (&&)
        // OR (||)
        // NOT (!)

        
    }
}
