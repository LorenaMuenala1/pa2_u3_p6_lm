package ec.com.uce.application.service;
import java.time.LocalDate;
import java.util.concurrent.CompletableFuture;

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
public class FacturaServiceCompletableFuture {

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

        this.facturaRep.persist(factura);

        Reporte rep = new Reporte();
        rep.setFecha(LocalDate.now());
        rep.setTipo("Xml");
        rep.setComentario("Reporte de la factura");
        CompletableFuture<Void> completableReporte =  
                    CompletableFuture.runAsync(()->this.reporteService.guardar(rep)
        );

        Mail mail = new Mail();
        mail.setAsunto("Factura Nueva");
        mail.setDestinatario("lore@gmail.com");
        mail.setFecha(LocalDate.now());
        mail.setMensaje("Se ha generado el reporte de su factura");

        CompletableFuture<Void> completableMail =  
                    CompletableFuture.runAsync(()-> this.mailService.guardar(mail)
        );

        CompletableFuture.allOf(completableReporte,completableMail).join();

       

    }

}
