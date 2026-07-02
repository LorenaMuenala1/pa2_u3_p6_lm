package ec.com.uce.application.service;

import ec.com.uce.domain.model.Reporte;
import jakarta.inject.Inject;

public class ReporteServiceTarea implements Runnable {

    //@Inject
    private ReporteService reporteService;
    private Reporte reporte;

    public ReporteServiceTarea(ReporteService reporteService, Reporte reporte) {
        this.reporteService = reporteService;
        this.reporte = reporte;
    }

    @Override
    public void run() {
        try {
            System.out.println("ReporteMail = " + reporteService);

            System.out.println("Entró al hilo Reporte");
            reporteService.guardar(reporte);
            System.out.println("Terminó Reporte");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
