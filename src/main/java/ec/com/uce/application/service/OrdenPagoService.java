package ec.com.uce.application.service;

import ec.com.uce.domain.model.OrdenPago;
import ec.com.uce.infrastructure.repository.OrdenPagoRepositoryImpl;
import ec.com.uce.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
@ApplicationScoped
@Transactional
public class OrdenPagoService {
    @Inject
    private OrdenPagoRepositoryImpl ordenRepo;

     @MedirTiempo
    public void guardar(OrdenPago ordenPago) {
        String hilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo OrdenPagoService: " + hilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        this.ordenRepo.persist(ordenPago);
    }

    public OrdenPago buscarPorId(Integer id) {

        return this.ordenRepo.findById(id);

    }


}
