package ec.com.uce.application.service;

import java.time.LocalDate;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import ec.com.uce.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaService {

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
        rep.setTipo("PDF");
        rep.setComentario("--FACTURA---");
        reporteService.guardar(rep);

        Mail mail = new Mail();
        mail.setAsunto("NUEVO MAIL");
        mail.setDestinatario("lore@gmail.com");
        mail.setFecha(LocalDate.now());
        mail.setMensaje("Se ha generado el reporte de su factura");
        mailService.guardar(mail);

    }

    public Factura buscarPorId(Integer id) {

        return this.facturaRep.findById(id);

    }

}
