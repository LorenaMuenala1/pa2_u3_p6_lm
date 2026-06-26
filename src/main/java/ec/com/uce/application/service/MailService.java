package ec.com.uce.application.service;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.infrastructure.repository.MailRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
@ApplicationScoped
@Transactional
public class MailService {

    @Inject
    private MailRepositoryImpl mailRepo;

    public void guardar(Mail mail){
        //mail.persist();
        this.mailRepo.persist(mail);
    }

    public Mail buscarPorId(Integer id){

        //return Mail.findById(id);

        return this.mailRepo.findById(id);

    }

}
