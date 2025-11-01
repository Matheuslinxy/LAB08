package Pagamento;

public class Pix implements MetodoPagamento{

        private String chavePix;

        public Pix(String chavePix) {
            this.chavePix = chavePix;
        }

        public String getChavePix() {
            return chavePix;
        }

        public void setChavePix(String chavePix) {
            this.chavePix = chavePix;
        }

    @Override
    public boolean processarPagamento(double valor) {
        if (valor > 0) {
            System.out.println("Pagamento de R$" + valor + " com Pix realizado para a chave: " + chavePix);
            return true;
        } else {
            System.out.println("Falha no pagamento via Pix.");
            return false;
        }
    }
}
