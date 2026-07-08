package ec.com.uce.application.service;

import ec.com.uce.domain.model.Estudiante;
import ec.com.uce.domain.repository.EstudianteRepository;
import ec.com.uce.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
@MedirTiempo
public class EstudianteService {

    @Inject
    private EstudianteRepository estudianteRepository;

    public void insertar(Estudiante estudiante) {
        this.estudianteRepository.insertar(estudiante);

    }

    public void actualizar(Estudiante estudiante) {
        this.estudianteRepository.actualizar(estudiante);
    }

    public Estudiante buscar(Integer id){
        return this.estudianteRepository.buscar(id);
    }

    public void eliminar(Integer id) {
        this.estudianteRepository.eliminar(id);
    }

    

}