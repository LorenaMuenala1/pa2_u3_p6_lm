package ec.com.uce.interceptor;

import java.util.Arrays;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
public class TiempoInterceptor {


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

        return resultado;

    }

}