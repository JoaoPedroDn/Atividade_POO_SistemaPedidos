public class PagamentoCartaoCredito implements IPagamento {

    public boolean processarPagamento(double pagamento) {
        if (pagamento < 200.0) {
            return true;
        } else {
            return false;
        }
    }
}
