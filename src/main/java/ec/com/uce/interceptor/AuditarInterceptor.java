package ec.com.uce.interceptor;

import java.time.LocalDateTime;
import java.util.Arrays;

import ec.com.uce.application.service.AuditoriaService;
import ec.com.uce.domain.model.Auditoria;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Auditar
@Interceptor
@Priority(2)
public class AuditarInterceptor {
 
    @Inject
    AuditoriaService auditoriaService;
 
    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {
 
        long inicio = System.currentTimeMillis();
 
        Object resultado = context.proceed();
 
        long fin = System.currentTimeMillis();
 
        String metodo = context.getMethod().getName();
        String argumentos = Arrays.toString(context.getParameters());
        int tiempo = (int) (fin - inicio);
 
        System.out.println("Método: " + metodo);
        System.out.println("Argumentos: " + argumentos);
        System.out.println("Tiempo: " + tiempo + " ms");
 
        
        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(metodo);
        auditoria.setArgumentos(argumentos);
        auditoria.setFechaHoraEjecucion(LocalDateTime.now());
        auditoria.setTiempoEjecucionMs(tiempo);
        
        auditoriaService.insertar(auditoria);
 
        return resultado;
 
    }
 

}