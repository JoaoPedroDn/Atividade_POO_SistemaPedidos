public class PagamentoBoleto implements IPagamento { ;

    public boolean processarPagamento(double pagamento) {
        if(pagamento<1000.0) {
            return true;
        }
        else {
            return false;
        }
    }
}
