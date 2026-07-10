package ec.com.uce.interceptor;

import java.time.LocalDateTime;

import ec.com.uce.application.service.AuditoriaService;
import ec.com.uce.domain.model.Auditoria;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Auditar
@Interceptor
public class AuditarInterceptor {

    @Inject
    private AuditoriaService auditoriaService;

    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {

        long inicio = System.currentTimeMillis();

        Object resultado = context.proceed();

        long fin = System.currentTimeMillis();

        String metodo = context.getMethod().getName();
        int tiempo = (int) (fin - inicio);

        //String argumentos = "";

        System.out.println("Método: " + metodo);
        System.out.println("Fecha: " + LocalDateTime.now());
        System.out.println("Tiempo: " + tiempo + " ms");

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(metodo);
        //auditoria.setArgumentos(argumento);
        auditoria.setFechaHoraEjecucion(LocalDateTime.now());
        auditoria.setTiempoEjecucionMs(tiempo);

        auditoriaService.insertar(auditoria);

        return resultado;
    }

}