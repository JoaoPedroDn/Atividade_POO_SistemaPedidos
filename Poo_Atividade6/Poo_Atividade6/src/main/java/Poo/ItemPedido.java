package Poo;

public class ItemPedido {
    private Produto produto;
    private int quantidade;

    public int getQuantidade() {
        return quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getSubtotal() {
        return produto.getPreco() * quantidade;
    }

    public ItemPedido(Produto produto, int quantidade){
        this.quantidade = quantidade;
        this.produto = produto;
    }
}
