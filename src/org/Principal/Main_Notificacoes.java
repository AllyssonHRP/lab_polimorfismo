package org.Principal;

import org.Polimorfismo.Notificacoes.EmailNotificacao;
import org.Polimorfismo.Notificacoes.Notificacao;
import org.Polimorfismo.Notificacoes.PushNotificacao;
import org.Polimorfismo.Notificacoes.SMSNotificacao;

import java.util.ArrayList;

public class Main_Notificacoes {
    public static void main(String[] args) {
        ArrayList<Notificacao> notificacoes = new ArrayList<>();

        notificacoes.add(new EmailNotificacao("usuario@email.com"));
        notificacoes.add(new SMSNotificacao("+55 11 91234-5678"));
        notificacoes.add(new PushNotificacao("TOKEN-ABC-123"));

        String mensagem = "Bem-vindo! Seu pedido foi processado com sucesso.";

        for (Notificacao n : notificacoes) {
            n.enviar(mensagem);
        }
    }
}
