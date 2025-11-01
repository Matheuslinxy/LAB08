package Pagamento;

import java.time.LocalDate;

public class Boleto implements MetodoPagamento {

        private String codigoBarra;
        private LocalDate dataVencimento;

        public Boleto(String codigoBarra, LocalDate dataVencimento) {
            this.codigoBarra = codigoBarra;
            this.dataVencimento = dataVencimento;
        }

        public String getCodigoBarra() {
            return codigoBarra;
        }

        public void setCodigoBarra(String codigoBarra) {
            this.codigoBarra = codigoBarra;
        }

        public LocalDate getDataVencimento() {
            return dataVencimento;
        }

        public void setDataVencimento(LocalDate dataVencimento) {
            this.dataVencimento = dataVencimento;
        }
    @Override
    public boolean processarPagamento(double valor) {
        System.out.println("Boleto gerado no valor de R$" + valor +
                ". Pague até " + dataVencimento + ".");
        return true;
    }

}
