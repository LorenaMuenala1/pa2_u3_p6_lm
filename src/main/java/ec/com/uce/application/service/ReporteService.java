package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.ReporteRepositoryImpl;
import ec.com.uce.interceptor.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ReporteService {

    @Inject
    private ReporteRepositoryImpl reporteRepo;

    public void guardar(Reporte reporte) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo ReporteService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());
        /*try {
            Thread.sleep(1000);
        } catch (Exception ex) {
        }
        */
        this.reporteRepo.persist(reporte);

    }

    @Auditar
    public void guardarListaReportes(List<Reporte> lista) {
        for (Reporte p : lista) {

            this.guardar(p);
        }
    }

    @Auditar
    public void guardarListaReportesParalelo(List<Reporte> lista) {
        lista.parallelStream().forEach(reporte->{
            //aqui programo toda a logica que quiero que se aplique a cada item de la lista
            this.guardar(reporte);
        });
    }

    public Reporte buscarPorId(Integer id) {

        return this.reporteRepo.findById(id);

    }

}
