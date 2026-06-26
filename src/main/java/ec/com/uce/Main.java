package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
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
        private FacturaService facturaService;

        @Inject
        private MailService mailService;

        @Inject
        private ReporteService reporteService;

        @Override
        public int run(String... args) throws Exception {
            System.out.println("Prueba ");

            Factura factura = new Factura();
            factura.setFecha(LocalDate.of(2023, 4, 1));
            factura.setRuc("8545263001");
            factura.setNumero("0001-003");

            //this.facturaService.guardar(factura);

            Factura fact = this.facturaService.buscarPorId(1);
            System.out.println("Numero de factura: " + fact.toString());

            Mail mail = new Mail();
            mail.setDestinatario("cliente@gmail.com");
            mail.setAsunto("Envío de factura");
            mail.setMensaje("Estimado cliente, se adjunta la factura de su compra. Gracias por su compra");
            mail.setFecha(LocalDate.now());
            //this.mailService.guardar(mail);

            Mail mail1= this.mailService.buscarPorId(1);
            System.out.println("Asunto del mail: " + mail1.toString());

            Reporte reporte = new Reporte();
            reporte.setNombre("Reporte de Facturas");
            reporte.setTipo("PDF");
            reporte.setFecha(LocalDate.now());
            reporte.setComentario("Reporte generado exitosamente.");
            //this.reporteService.guardar(reporte);

            Reporte rep = this.reporteService.buscarPorId(1);
            System.out.println("Tipo del reporte " + rep.toString());

            return 0;
        }

    }

}
