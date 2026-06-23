package Secao5;

public class Funcoes5 {
    public static void main(String[] args) {
        
        // 5 - Funcões com condicionais

        String r1 = verificarAcesso(18, true, true);
        System.out.println(r1);

        // 6 - funções com switch

        System.out.println(diasDaSemana(3));

        //7 - System.exit
        verificarAutentificacao("Admin", "SenhaSegura");
        System.out.println("oi");

        //8 - Documentação função

        System.out.println(calcularMedia(2, 3, 8));
    }

    public static String verificarAcesso (int idade, 
        boolean temCarteira, 
        boolean temHistoricoNegativo){
            if (idade >= 18 && temCarteira && !temHistoricoNegativo){
                return "Acesso permitido: todos os critérios atendidos!";
            }else if(idade >= 18 && temCarteira && temHistoricoNegativo){
                return "Acesso negado: Histórico negativo detectado";
            }else{
                return "Acesso negado, Critérios não atendidos";
            }
        }

    public static String diasDaSemana (int dia){
        switch (dia){
            case 1:
                return "Domingo";
            case 2:
                return "Segunda";
            case 3:
                return "Terça";
            case 4:
                return "Quarta";
            case 5:
                return "Quinta";
            case 6:
                return "Sexta";
            case 7:
                return "Sábado";

            default:
            return "Dia inválido";
        } 
    }

    public static void verificarAutentificacao (String usuario, String senha){
        if (!usuario.equals("Admin") || !senha.equals("SenhaSegura")){
            System.out.println("Autentificação falhou !");
            System.exit(1);
        }

        System.out.println("Autentificação bem sucedida !");
    }
    /**
     * Calcula a média de três números inteiros
     * @param num1
     * @param num2
     * @param num3
     * @return
     */
    public static double calcularMedia (int num1, int num2, int num3){
        return (num1 + num2 + num3) / 3;
    }
}
