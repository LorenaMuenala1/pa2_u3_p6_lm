package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.MensajeTexto;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MensajeTextoRepositoryImpl implements PanacheRepositoryBase<MensajeTexto, Integer>{

}
