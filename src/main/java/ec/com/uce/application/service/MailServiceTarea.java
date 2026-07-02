package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import jakarta.inject.Inject;
public class MailServiceTarea implements Runnable{

    //@Inject
    private MailService mailService;

    private Mail mail;

    
    public MailServiceTarea(MailService mailService, Mail mail) {
        this.mailService = mailService;
        this.mail = mail;

    }
    //este metodo se ejecuta en un hilo en especifico
     @Override
    public void run() {
        try {
           System.out.println("mailService = " + mailService);
            System.out.println("Entró al hilo Mail");
            mailService.guardar(mail);
            System.out.println("Terminó Mail");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
