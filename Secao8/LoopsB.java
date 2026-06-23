package Secao8;

public class LoopsB {
    public static void main(String[] args) {
        
        // 8 -- Loops com rótulos

        //Rótulos externos e internos

        externo:
        for (int i = 0; i < 5; i++){
            interno:
            for (int j = 0; j < 5; j++){
                if (i == 2 && j == 2){
                    break externo;
                }
                System.out.println("i: " + i + " j: " + j);
            }
        }
    }
    
}
