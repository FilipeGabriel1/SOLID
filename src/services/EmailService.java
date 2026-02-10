package services;

/**
 * SRP - RESPONSABILIDADE ÚNICA:
 * 
 * Antes: Envio de email misturado no método processOrder
 * Depois: Classe dedicada APENAS ao envio de notificações
 * 
 * Facilita: Trocar implementação (SMTP real, queue, etc) sem afetar outras partes
 */
public class EmailService {

    public void sendEmail(String email){
        System.out.println("Enviando email para: " + email);
    }

}

