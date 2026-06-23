package Secao5;

public class Funcoes {
    public static void main(String[] args) {
        
        //1 - Criando a primeira função
        //Tanto funções como variáveis, a gente nomeia
        saudacao();

        // 2 - Parâmetros
        soma(2, 4);
        soma(76, 89);

        // 3 - Return
        saudacao("Kauã");

        int numero = 50;
        int numeroDobrado = dobrar(numero);
        System.out.println(numeroDobrado);

        //4 - Retorno em variável
        String r1 = verificarPar(2);

        String r2 = verificarPar(3);

        System.out.println(r1);
        System.out.println(r2);

    }

    // NÍVEL DE ACESSO, STATIC => não preciso instanciar classe para executar, TIPO DE RETORNO
    // NOME, OS PARENTESES (ARGS), BLOCO {}
    public static void saudacao(){
        System.out.println("Olá, esta é a minha primeira função ");

    }

    public static void soma(int a, int b){
        int resultado = a + b;
        System.out.println("O resultado da soma é: " + resultado);
    }

    public static void saudacao(String nome){
        System.out.println("Olá, " + nome + ", esta tudo bem ?");
    }

    public static int dobrar(int n){
        return n * 2;
    }

    public static String verificarPar (int n) {
        if (n% 2 == 0){
            return "o número " +n+ " é par";
        }else{
            return "o Número "+ n + " Não é par";
        }
    }

}
