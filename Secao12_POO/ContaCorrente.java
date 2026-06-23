package Secao12_POO;

public class ContaCorrente {
    
    private String titular;
    private double saldo;
    private double limiteSaque;


    public ContaCorrente(String titular, double saldo, double limiteSaque){
        this.titular = titular;
        this.saldo = saldo;
        this.limiteSaque = limiteSaque;
    }

    public void depositar(double money){

        if(money > 0){
            this.saldo += money;
        }else{
            System.out.println("Deposite um valor válido");
        }
        
    }

    public void sacar(double money){
        if(money <= saldo && money <= this.limiteSaque){
            this.saldo -= money;
        }else{
            System.out.println("Esse valor não pode ser sacado !!");
        }
    }

    public void exibirSaldo(){
        System.out.println("Sua conta tem atualemnte: R$" + this.saldo + " de saldo");
    }
}
