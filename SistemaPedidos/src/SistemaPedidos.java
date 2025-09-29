import java.time.LocalDate;

public class SistemaPedidos {
    public static void main(String[] args) {
        Cliente c1 = new ClientePF("Jedeilson", "jedeilsonnaraujo@gmail.com", "786.465.331.05");
        Cliente c2 = new ClientePJ("Isabela", "isabeladamendes@gmail.com", "003126580");

        Produto teclado = new Produto("Fortrek Teclado Gamer BLACK EAGLE", 100.00);
        Produto mousepad = new Produto("Mouse Pad Preto", 25.00);
        Produto mouse = new Produto("Mouse Dell sem fio - WM118", 25.00);

        ItemPedido item1 = new ItemPedido(teclado, 1);
        ItemPedido item2 = new ItemPedido(mousepad, 2);
        ItemPedido item3 = new ItemPedido(mouse, 2);

        ItemPedido[] Itens = {item1, item2, item3};

        Pedidos pedido1 = new Pedidos(2003594, "Processando", LocalDate.now(), c1);
        pedido1.adicionarItem(teclado, 1);
        pedido1.adicionarItem(mouse, 2);

        pedido1.setMetodopagamento(new PagamentoCartaoCredito());

        double valorTotal = pedido1.CalculaTotal();

       if(pedido1.getMetodopagamento().processarPagamento(valorTotal)) {
           String valorFormatado = String.format("%.2f", valorTotal);
           System.out.println("Valor Total Do Pedido: R$ " + valorFormatado);
       }
       else{
           System.out.println("ERRO!, pedido cancelado!");
       }


        Pedidos pedido2 = new Pedidos(294655, "Processando", LocalDate.now(), c2);
        pedido2.adicionarItem(mousepad, 4);
        pedido2.adicionarItem(teclado, 4);

        pedido2.setMetodopagamento(new PagamentoCartaoCredito());

        valorTotal = pedido2.CalculaTotal();

        if(pedido2.getMetodopagamento().processarPagamento(valorTotal)) {
            String valorFormatado = String.format("%.2f", valorTotal);
            System.out.println("Valor Total Do Pedido: R$ " + valorFormatado);
        }
        else{
            System.out.println("ERRO!, pedido cancelado!");
        }

        Pedidos pedido4 = new Pedidos(157995, "Processando", LocalDate.now(), c2);
        pedido4.adicionarItem(mousepad, 4);
        pedido4.adicionarItem(teclado, 7);

        pedido4.setMetodopagamento(new PagamentoBoleto());

        valorTotal = pedido4.CalculaTotal();

        if(pedido4.getMetodopagamento().processarPagamento(valorTotal)) {
            String valorFormatado = String.format("%.2f", valorTotal);
            System.out.println("Valor Total Do Pedido: R$ " + valorFormatado);
        }
        else{
            System.out.println("ERRO!, pedido cancelado!");
        }

        Pedidos pedido3 = new Pedidos(100035, "Processando", LocalDate.now(), c2);
        pedido3.adicionarItem(mousepad, 4);
        pedido3.adicionarItem(teclado, 14);

        pedido3.setMetodopagamento(new PagamentoBoleto());

        valorTotal = pedido3.CalculaTotal();

        if(pedido3.getMetodopagamento().processarPagamento(valorTotal)) {
            String valorFormatado = String.format("%.2f", valorTotal);
            System.out.println("Valor Total Do Pedido: R$ " + valorFormatado);
        }
        else{
            System.out.println("ERRO!, pedido cancelado!");
        }
    }
}
