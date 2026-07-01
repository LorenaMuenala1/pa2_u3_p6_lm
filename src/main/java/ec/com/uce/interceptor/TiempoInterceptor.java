package ec.com.uce.interceptor;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
public class TiempoInterceptor {
    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {

        String nombreMetodo = context.getMethod().getName();
        long inicio = System.currentTimeMillis();
        System.out.println("iniciando Metodo: " + nombreMetodo);

        try {
            return context.proceed();
        } finally {
            long fin = System.currentTimeMillis();
            System.out.println("Tiempo de ejecución del método " + nombreMetodo + ": " + (fin - inicio) + " ms");
        }
    }

}
