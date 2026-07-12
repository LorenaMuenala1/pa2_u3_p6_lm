package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.domain.model.MensajeTexto;
import ec.com.uce.infrastructure.repository.MensajeTextoRepositoryImpl;
import ec.com.uce.interceptor.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;


@ApplicationScoped
@Transactional
public class MensajeTextoService {
    @Inject
    private MensajeTextoRepositoryImpl mensajeRepo;

     public void guardar(MensajeTexto mensaje) {
        this.mensajeRepo.persist(mensaje);

    }


    @Auditar
    public void guardarListaMensajes(List<MensajeTexto> lista) {
        for (MensajeTexto m : lista) {
            this.mensajeRepo.persist(m);
        }
    }

     @Auditar
    public void guardarListaMensajesParalelo(List<MensajeTexto> lista) {
        lista.parallelStream().forEach(mensaje->{
            this.mensajeRepo.persist(mensaje);
        });
    }


}
