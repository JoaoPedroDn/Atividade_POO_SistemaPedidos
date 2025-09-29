import java.time.LocalDate;

public class Pedidos {
    private int numero;
    private LocalDate data;
    private String status;
    private ItemPedido[] itens;
    private Cliente cliente;
    private IPagamento metodopagamento;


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
        ItemPedido[] novoitem = new ItemPedido[itens.length + 1];

        for(int i=0; i < itens.length; i++ ) {
            novoitem[i] = itens[i];
        }
        novoitem[itens.length] = new ItemPedido(produto, quantidade);
        itens = novoitem;
    }

    public double CalculaTotal() {
        double total = 0.0;
        for(int i = 0; i < itens.length; i++) {
            total += itens[i].getSubtotal();
        }
        return total;
    }

    public IPagamento getMetodopagamento() {
        return metodopagamento;
    }

    public void setMetodopagamento(IPagamento metodopagamento) {
        this.metodopagamento = metodopagamento;
    }
}
