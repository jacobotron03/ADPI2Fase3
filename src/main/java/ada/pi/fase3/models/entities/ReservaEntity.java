package ada.pi.fase3.models.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "reservas")
public class ReservaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Basic
    @NotEmpty(message="El nombre no puede estar vacío")
    @Size(max = 50, message = "El nombre puede tener máximo 50 caracteres")
    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Basic
    @NotEmpty(message="El teléfono no puede estar vacío")
    @Size(max = 13, message = "El teléfono puede tener máximo 13 caracteres")
    @Column(name = "telefono", nullable = false, length = 13)
    private String telefono;

    @Basic
    @NotEmpty(message="El deporte no puede estar vacío")
    @Size(max = 10, message = "El deporte puede tener máximo 10 caracteres")
    @Column(name = "deporte", nullable = false, length = 10)
    private String deporte;

    @Basic
    @NotEmpty(message="El dia no puede estar vacío")
    @Size(max = 11, message = "El dia puede tener máximo 10 caracteres")
    @Column(name = "dia", nullable = false, length = 11)
    private String dia;

    @Basic
    @NotEmpty(message="La hora no puede estar vacío")
    @Size(max = 6, message = "La hora puede tener máximo 6 caracteres")
    @Column(name = "hora", nullable = false, length = 6)
    private String hora;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDeporte() {
        return deporte;
    }

    public void setDeporte(String deporte) {
        this.deporte = deporte;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

}