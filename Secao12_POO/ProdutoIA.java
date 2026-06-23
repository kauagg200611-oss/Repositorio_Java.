package Secao12_POO;

public class ProdutoIA {
    
    private String nome;
    private double preco;
    private int quantidade;

    public ProdutoIA(String nome, double preco, int quantidade){

        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;

    }

    public double valorTotalEmEstoque(){
        double precoTotal = preco * quantidade;
        return precoTotal;
    }

    public void setNome (String nome){
        this.nome = nome;
    }

    public void setPreco (double preco){
        this.preco = preco;
    }

    public void setQuantidade (int quantidade){
        this.quantidade = quantidade;
    }

    public String getNome (){
        return nome;
    }

    public double getPreco (){
        return preco;
    }

    public int getQuantidade (){
        return quantidade;
    }
}

