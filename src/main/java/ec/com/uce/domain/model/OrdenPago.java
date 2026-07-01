package ec.com.uce.domain.model;

import java.time.LocalDate;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "orden_pago")
public class OrdenPago extends PanacheEntityBase {

    @Id
    @Column(name = "ord_id")
    @SequenceGenerator(name = "seq_orden_pago_generator", sequenceName = "seq_orden_pago", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_orden_pago_generator")
    private Integer id;

    @Column(name = "ord_numero")
    private String numero;

    @Column(name = "ord_fecha")
    private LocalDate fecha;

    @Column(name = "ord_valor")
    private Double valor;

    @Column(name = "ord_estado")
    private String estado;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "OrdenPago [id=" + id + ", numero=" + numero + ", fecha=" + fecha
                + ", valor=" + valor + ", estado=" + estado + "]";
    }

}