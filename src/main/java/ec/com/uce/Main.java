package ec.com.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.MensajeTextoService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.MensajeTexto;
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
    private ReporteService reporteService;

    @Inject
    private MensajeTextoService mensajeTextoService;

    @Override
    public int run(String... args) throws Exception {

      /* 
      List<Reporte> lista = new ArrayList<>();
      for (int i = 0; i < 1; i++) {
        Reporte r1 = new Reporte();
        r1.setNombre("Texto prueba Paralelo");
        r1.setComentario("completado");
        r1.setFecha(LocalDate.now());
        r1.setTipo("XML");
        lista.add(r1);

      }

      //this.reporteService.guardarListaReportesParalelo(lista);
      //this.reporteService.guardarListaReportes(lista);

      */
      
       List<MensajeTexto> listaMensajes = new ArrayList<>();
        for(int i=0; i < 500000; i++){
        MensajeTexto mensaje = new MensajeTexto();
        mensaje.setEncabezado("Anuncio Imporante");
        mensaje.setNumero("0980505731");
        mensaje.setDescripcion("Su plan de telefonia ha vencido");
        mensaje.setObservaciones("Este mensaje es automatico. NO RESPONDER ");
        mensaje.setFecha(LocalDate.now());
        listaMensajes.add(mensaje);
        }
       
       //this.mensajeTextoService.guardarListaMensajes(listaMensajes);
      
       this.mensajeTextoService.guardarListaMensajesParalelo(listaMensajes);

       

      return 0;

    }

  }

}
