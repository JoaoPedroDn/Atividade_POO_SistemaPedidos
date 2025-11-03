package Poo;

import java.time.LocalDate;

public class Pedidos {
    private int numero;
    private LocalDate data;
    private String status;
    private ItemPedido[] itens;
    private Cliente cliente;
    private IPagamento metodopagamento;
    private double desconto = 0.0;


    public int getNumero() {
        return numero;
    }

    public LocalDate getData() {
        return data;
    }

    public String getStatus() {
        return status;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ItemPedido[] getItens() {
        return itens;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setItens(ItemPedido[] itens) {
        this.itens = itens;
    }

    public Pedidos(int numero, String status, LocalDate data, Cliente cliente) {
        this.numero = numero;
        this.status = status;
        this.data = data;
        this.cliente = cliente;
        this.itens = new ItemPedido[0];
    }

    public void adicionarItem(Produto produto, int quantidade) {

        for(int i=0; i < itens.length; i++ ) {
            if(itens[i].getProduto().equals(produto)) {
                itens[i].setQuantidade(itens[i].getQuantidade() + quantidade);
                return;
            }

        }
        ItemPedido[] novoitem = new ItemPedido[itens.length + 1];

        for( int i=0; i < itens.length; i++ ) {
            novoitem[i] = itens[i];
        }
        novoitem[itens.length] = new ItemPedido(produto, quantidade);
        itens = novoitem;
    }

    public void removerItem(ItemPedido item) {
        if (itens.length == 0) {
            return;
        }

        ItemPedido[] novoArray = new ItemPedido[itens.length - 1];
        int j = 0;

        for (int i = 0; i < itens.length; i++) {
            if (itens[i] != item) {
                novoArray[j] = itens[i];
                j++;
            }
        }

        itens = novoArray;
    }


    public double CalculaTotal() {
        double total = 0.0;
        for(int i = 0; i < itens.length; i++) {
            total += itens[i].getSubtotal();
        }
        return total - desconto;
    }

    public IPagamento getMetodopagamento() {
        return metodopagamento;
    }

    public void setMetodopagamento(IPagamento metodopagamento) {
        this.metodopagamento = metodopagamento;
    }

    public void aplicarDesconto(double desconto) {
        this.desconto = desconto;
    }

    public boolean confirmarPedido() {
        if (!status.equals("PENDENTE")) {
            return false;
        }

        if (metodopagamento == null) {
            return false;
        }

        boolean aprovado = metodopagamento.processarPagamento(this.CalculaTotal());

        if (aprovado) {
            status = "PROCESSANDO";
        } else {
            status = "PENDENTE";
        }

        return aprovado;
    }

}
