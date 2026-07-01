package ec.com.uce.application.service;

import ec.com.uce.domain.model.Email;
import ec.com.uce.infrastructure.repository.EmailRepositoryImpl;
import ec.com.uce.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EmailService {

    @Inject
    private EmailRepositoryImpl mailRepo;

    @MedirTiempo
    public void guardar(Email mail) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo EmailService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        this.mailRepo.persist(mail);
    }

    public Email buscarPorId(Integer id) {

        return this.mailRepo.findById(id);

    }

}
