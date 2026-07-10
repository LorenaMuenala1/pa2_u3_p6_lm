package ec.com.uce.domain.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "mensaje_texto")
public class MensajeTexto {
     @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_mensaje_generator")
    @SequenceGenerator(name = "seq_mensaje_generator", sequenceName = "seq_mensaje", allocationSize = 1)
    @Column(name = "msj_id")
    private Integer id;

    @Column(name = "msj_encabezado")
    private String encabezado;

    @Column(name = "msj_numero")
    private String numero;

    @Column(name = "msj_mensaje")
    private String descripcion;

    @Column(name = "msj_fecha")
    private LocalDate fecha;

    @Column(name = "msj_observaciones")
    private String observaciones;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEncabezado() {
        return encabezado;
    }

    public void setEncabezado(String encabezado) {
        this.encabezado = encabezado;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    
                  

}
