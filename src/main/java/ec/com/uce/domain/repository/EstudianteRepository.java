package ec.com.uce.domain.repository;

import ec.com.uce.domain.model.Estudiante;

public interface EstudianteRepository {
    void insertar(Estudiante estudiante);
    void actualizar(Estudiante estudiante);
    void eliminar(Integer id);
    Estudiante buscar(Integer id);

}
