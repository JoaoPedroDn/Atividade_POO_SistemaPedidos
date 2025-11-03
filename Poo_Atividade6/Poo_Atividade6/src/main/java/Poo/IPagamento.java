package Poo;

public interface IPagamento {
    boolean processarPagamento(double pagamento);

    StatusPagamento getStatus();
}
