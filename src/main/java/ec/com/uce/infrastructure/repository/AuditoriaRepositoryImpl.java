package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Auditoria;
import ec.com.uce.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    
    @Inject
    private EntityManager em;

    @Override
    public void insertar(Auditoria auditoria) {
        this.em.persist(auditoria);
    }

    @Override
    public void actualizar(Auditoria auditoria) {
        this.em.merge(auditoria);
    }

    @Override
    public void eliminar(Integer id) {
    }

}
