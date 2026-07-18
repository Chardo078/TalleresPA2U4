package uce.com.rg.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MailService {

    public void enviarMail(String destino, String asunto, String cuerpo) {
        String hiloname = Thread.currentThread().getName();
        System.out.println("NOMBRE HILO facturaservice " + hiloname);
        System.out.println("id: " + Thread.currentThread().threadId());
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        System.out.println("SE ENVIA UN MAILL A: " + destino);
    }

}
