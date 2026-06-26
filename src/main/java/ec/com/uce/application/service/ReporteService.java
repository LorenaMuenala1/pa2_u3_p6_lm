package ec.com.uce.application.service;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
@ApplicationScoped
@Transactional
public class ReporteService {

    @Inject
    private ReporteRepositoryImpl reporteRepo;

     public void guardar(Reporte reporte) {

        reporte.persist();
        //this.reporteRepo.persist(factura);

    }

    public Reporte buscarPorId(Integer id) {
        return Reporte.findById(id);
        //return this.reporteRepo.findById(id);

    }
    

}
