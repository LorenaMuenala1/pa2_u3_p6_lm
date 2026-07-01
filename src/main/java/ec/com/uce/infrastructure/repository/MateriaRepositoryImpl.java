package ec.com.uce.infrastructure.repository;

import ec.com.uce.domain.model.Materia;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MateriaRepositoryImpl implements PanacheRepositoryBase<Materia,Integer>{

}
