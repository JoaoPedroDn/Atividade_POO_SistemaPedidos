package Poo;

public class PagamentoCartaoCredito implements IPagamento {

    private StatusPagamento statuspagamento = StatusPagamento.PENDENTE;

    public boolean processarPagamento(double pagamento) {
        if (pagamento>= 0 && pagamento < 5000.0) {
            statuspagamento = StatusPagamento.APROVADO;
            return true;
        } else {
            statuspagamento = StatusPagamento.RECUSADO;
            return false;
        }
    }

    public StatusPagamento getStatus(){
        return this.statuspagamento;
    }
}
