package ec.com.uce.application.service;
import ec.com.uce.domain.model.Materia;
import ec.com.uce.infrastructure.repository.MateriaRepositoryImpl;
import ec.com.uce.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
@ApplicationScoped
@Transactional
public class MateriaService {

    @Inject
    private MateriaRepositoryImpl materiaRepo;

    @MedirTiempo
    public void guardar(Materia materia) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo MateriaService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        this.materiaRepo.persist(materia);
    }

    public Materia buscarPorId(Integer id) {

        return this.materiaRepo.findById(id);

    }

}
