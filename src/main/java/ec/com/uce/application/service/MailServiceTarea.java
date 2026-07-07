package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

@Dependent
public class MailServiceTarea implements Runnable {

    @Inject
    private MailService mailService;

    private Mail mail;

  




    public void setMail(Mail mail) {
        this.mail = mail;
    }






    // este metodo se ejecuta en un hilo en especifico
    @Override
    public void run() {
        try {
            String nombreHilo = Thread.currentThread().getName();
            System.out.println("Nombre del hilo MailServiceTarea: " + nombreHilo);
            System.out.println("ID: " + Thread.currentThread().threadId());
            System.out.println("Entró al hilo Mail");
            this.mailService.guardar(this.mail);
            System.out.println("Terminó Mail");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
