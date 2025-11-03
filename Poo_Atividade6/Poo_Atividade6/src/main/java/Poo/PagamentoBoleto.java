package Poo;

public class PagamentoBoleto implements IPagamento { ;

    private StatusPagamento statusPagamento = StatusPagamento.PENDENTE;

    public boolean processarPagamento(double pagamento) {
        statusPagamento = StatusPagamento.APROVADO;
        return true;
    }

    public StatusPagamento getStatus() {
        return this.statusPagamento;
    }
}
