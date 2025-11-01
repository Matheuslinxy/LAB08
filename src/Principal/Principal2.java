package Principal;
import Pagamento.Boleto;
import Pagamento.CartaoCredito;
import Pagamento.MetodoPagamento;
import Pagamento.Pix;
import java.time.LocalDate;

public class Principal2 {

        public static void realizarPagamento(MetodoPagamento metodo, double valor) {
            boolean sucesso = metodo.processarPagamento(valor);
            if (sucesso) {
                System.out.println(" Pagamento concluído com sucesso!");
            } else {
                System.out.println(" Falha ao processar o pagamento.");
            }
        }

        public static void main(String[] args) {
            MetodoPagamento cartao = new CartaoCredito("1234 5678 9012 3456", "Matheus Souza", "12/28");
            MetodoPagamento boleto = new Boleto("83620000002-12345678901234567890123456789012345678901234", LocalDate.now().plusDays(5));
            MetodoPagamento pix = new Pix("matheus@banco.com");

            realizarPagamento(cartao, 150.00);
            realizarPagamento(boleto, 320.50);
            realizarPagamento(pix, 75.00);
        }


}
