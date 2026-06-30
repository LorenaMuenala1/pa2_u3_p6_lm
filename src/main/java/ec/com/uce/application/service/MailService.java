package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import ec.com.uce.infrastructure.repository.MailRepositoryImpl;
import ec.com.uce.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MailService {

    @Inject
    private MailRepositoryImpl mailRepo;

    @MedirTiempo
    public void guardar(Mail mail) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo MailService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        this.mailRepo.persist(mail);
    }

    public Mail buscarPorId(Integer id) {

        return this.mailRepo.findById(id);

    }

}
