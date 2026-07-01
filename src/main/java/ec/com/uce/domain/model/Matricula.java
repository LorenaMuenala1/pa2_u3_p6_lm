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
@Table(name = "matricula")
public class Matricula extends PanacheEntityBase {

    @Id
    @Column(name = "matr_id")
    @SequenceGenerator(name = "seq_matricula_generator", sequenceName = "seq_matricula", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_matricula_generator")
    private Integer id;

    @Column(name = "matr_fecha")
    private LocalDate fecha;

    @Column(name = "matr_periodo")
    private String periodo;

    @Column(name = "matr_valor")
    private Double valor;


    @Override
    public String toString() {
        return "Matricula [id=" + id + ", fecha=" + fecha + ", periodo=" + periodo
                + ", valor=" + valor + "]";
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

}