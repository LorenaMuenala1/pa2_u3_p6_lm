package ec.com.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import ec.com.uce.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacturaServiceParalelo {

    @Inject
    private FacturaRepositoryImpl facturaRep;

    @Inject
    private ReporteService reporteService;

    @Inject
    private MailService mailService;

    @MedirTiempo
    public void guardar(Factura factura) {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo FacturaService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        facturaRep.persist(factura);

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Reporte rep = new Reporte();
        rep.setFecha(LocalDate.now());
        rep.setTipo("PDF");
        rep.setComentario("Reporte de la factura");

        ReporteServiceTarea reporteTarea = new ReporteServiceTarea(reporteService,rep);
        executorService.submit(reporteTarea);

        Mail mail = new Mail();
        mail.setAsunto("Factura");
        mail.setDestinatario("carla@gmail.com");
        mail.setFecha(LocalDate.now());
        mail.setMensaje("Se ha generado el reporte de su factura");

        MailServiceTarea mailTarea = new MailServiceTarea(mailService,mail);

        executorService.submit(mailTarea);

        executorService.shutdown();

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }

}
