package Principal;
import Notificações.EmailNotificacao;
import Notificações.Notificacao;
import Notificações.PushNotificacao;
import Notificações.SMSNotificacao;

import java.util.ArrayList;

public class Principal3 {

        public static void main(String[] args) {

            Notificacao email = new EmailNotificacao("matheus@exemplo.com");
            Notificacao sms = new SMSNotificacao("+55 62 99999-9999");
            Notificacao push = new PushNotificacao("TOKEN-ABC123");


            ArrayList<Notificacao> listaNotificacoes = new ArrayList<>();
            listaNotificacoes.add(email);
            listaNotificacoes.add(sms);
            listaNotificacoes.add(push);


            for (Notificacao n : listaNotificacoes) {
                n.enviar("Seu pedido foi confirmado com sucesso!");
            }
        }
}
