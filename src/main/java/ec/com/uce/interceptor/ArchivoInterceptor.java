package ec.com.uce.interceptor;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Archivo
@Interceptor
@Priority(1)
public class ArchivoInterceptor {

    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {

        Object resultado = context.proceed();

        String carpeta = "C:/Users/fing.labcom/Downloads";
        File directorio = new File(carpeta);

        if (!directorio.exists()) {
            directorio.mkdirs();
        }

        String ruta = carpeta + "/auditoria1.txt";

        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta, true))) {

            String metodo = context.getMethod().getName();
            LocalDateTime fecha = LocalDateTime.now();

            pw.println("Método: " + metodo);
            pw.println("Fecha: " + fecha);
            pw.println("--------------------------------");

            // Mostrar en consola
            System.out.println("===== AUDITORÍA =====");
            System.out.println("Método: " + metodo);
            System.out.println("Fecha: " + fecha);
            System.out.println("Archivo: " + ruta);
            System.out.println("=====================");

        }
        return resultado;
    }
}
