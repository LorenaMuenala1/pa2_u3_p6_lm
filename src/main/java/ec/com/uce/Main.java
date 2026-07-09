package ec.com.uce;

import ec.com.uce.application.service.AuditoriaService;
import ec.com.uce.application.service.EstudianteService;
import ec.com.uce.domain.model.Estudiante;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {
    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private EstudianteService estudianteService;

        @Inject
        private AuditoriaService auditoriaService;

        @Override
        public int run(String... args) throws Exception {

            // INSERTAR
            Estudiante estudiante = new Estudiante();
            estudiante.setNombre("Camila");
            estudiante.setApellido("Muenala");
            estudiante.setCedula("1723456789");
            estudiante.setCorreo("lorena@gmail.com");

            estudianteService.insertar(estudiante);

            // ACTUALIZAR
            estudiante.setNombre("Lorena Alexandra");
            estudianteService.actualizar(estudiante);

            // ELIMINAR
            //estudianteService.eliminar(9);

            return 0;
        }

    }

}
