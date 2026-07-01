package ec.com.uce.application.service;

import ec.com.uce.domain.model.Matricula;
import ec.com.uce.infrastructure.repository.MatriculaRepositoryImpl;
import ec.com.uce.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
@ApplicationScoped
@Transactional
public class MatriculaService {

    @Inject
    private MatriculaRepositoryImpl matriculaRepo;

     @MedirTiempo
    public void guardar(Matricula matricula) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo MatriculaService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        this.matriculaRepo.persist(matricula);
    }

    public Matricula buscarPorId(Integer id) {

        return this.matriculaRepo.findById(id);

    }

    

}
