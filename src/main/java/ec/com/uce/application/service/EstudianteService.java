package ec.com.uce.application.service;

import ec.com.uce.domain.model.Estudiante;
import ec.com.uce.domain.repository.EstudianteRepository;
import ec.com.uce.interceptor.Archivo;
import ec.com.uce.interceptor.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional

public class EstudianteService {

    @Inject
    private EstudianteRepository estudianteRepository;

    @Auditar
    @Archivo
    public void insertar(Estudiante estudiante) {
        this.estudianteRepository.insertar(estudiante);
    }

    @Auditar
    public void actualizar(Estudiante estudiante) {
        this.estudianteRepository.actualizar(estudiante);
    }

    @Auditar
    public Estudiante buscar(Integer id) {
        return this.estudianteRepository.buscar(id);
    }

    @Auditar
    public void eliminar(Integer id) {
        this.estudianteRepository.eliminar(id);
    }

}