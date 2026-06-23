package Secao12_POO;

public class ContaBancaria {
    
    private String titular;
    private String CPF;
    private double saldo;
    
    public void setTitular(String titular){


        //Logica para validar ou manipular
        if(titular !=null && !titular.isEmpty()){
            this.titular = titular;
        }else{
            System.out.println("Titular inválido. O nome não pode ser vazio.");
        }

    } 

    public void setSaldo (double saldo){

        if(saldo >= 0){
            this.saldo = saldo;
        }else{
            System.out.println("O valor precisa ser positivo");
        }
        
    }

    public String getTitular(){
        return titular; 
    }

    public String informacoes(){
        return "Titular: " + titular + ", CPF: " + CPF + ", Saldo: " + saldo;
    }

    public String getCPF() {
        return CPF;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }


}   


