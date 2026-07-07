package ec.com.uce.application.service;

import ec.com.uce.domain.model.Reporte;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

@Dependent
public class ReporteServiceTarea implements Runnable {

    @Inject
    private ReporteService reporteService;
    private Reporte reporte;


    public void setReporte(Reporte reporte) {
        this.reporte = reporte;
    }


    @Override
    public void run() {
        try {

            String nombreHilo = Thread.currentThread().getName();
            System.out.println("Nombre del hilo ReporteServiceTarea: " + nombreHilo);
            System.out.println("ID: " + Thread.currentThread().threadId());

            System.out.println("Entró al hilo Reporte");
            reporteService.guardar(reporte);
            System.out.println("Terminó Reporte");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
