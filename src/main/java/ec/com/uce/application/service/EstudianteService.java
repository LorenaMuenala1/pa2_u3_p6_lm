package ec.com.uce.application.service;

import java.time.LocalDate;

import ec.com.uce.domain.model.Email;
import ec.com.uce.domain.model.Estudiante;
import ec.com.uce.domain.model.Matricula;
import ec.com.uce.domain.model.OrdenPago;
import ec.com.uce.infrastructure.repository.EstudianteRepositoryImpl;
import ec.com.uce.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteService {

    @Inject
    private EstudianteRepositoryImpl estudianteRepo;

    @Inject
    private MatriculaService matriculaService;

    @Inject
    private OrdenPagoService ordenPagoService;

    @Inject
    private EmailService emailService;

    @MedirTiempo
    public void guardar(Estudiante estudiante) {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo EstudianteService: " + nombreHilo);
        System.out.println("ID: " + Thread.currentThread().threadId());

        // Guardar estudiante
        this.estudianteRepo.persist(estudiante);

        // Crear matrícula
        Matricula matricula = new Matricula();
        matricula.setFecha(LocalDate.now());
        matricula.setPeriodo("2026-A");
        matricula.setValor(250.00);
        matriculaService.guardar(matricula);

        // Crear orden de pago
        OrdenPago orden = new OrdenPago();
        orden.setNumero("ORD-001");
        orden.setFecha(LocalDate.now());
        orden.setValor(250.00);
        orden.setEstado("PENDIENTE");
        ordenPagoService.guardar(orden);

        // Enviar correo
        Email email = new Email();
        email.setDestinatario(estudiante.getCorreo());
        email.setAsunto("Matrícula registrada");
        email.setMensaje("Su matrícula fue registrada correctamente.");
        email.setFecha(LocalDate.now());
        emailService.guardar(email);
    }

    public Estudiante buscarPorId(Integer id) {
        return this.estudianteRepo.findById(id);
    }
}