package model;

public class Clases {

    private int idClase;
    private String nombre;
    private String instructor;
    private String horario;

    // =========================
    // CONSTRUCTOR VACÍO
    // =========================
    public Clases() {
    }

    // =========================
    // CONSTRUCTOR COMPLETO
    // =========================
    public Clases(int idClase, String nombre, String instructor, String horario) {
        this.idClase = idClase;
        this.nombre = nombre;
        this.instructor = instructor;
        this.horario = horario;
    }

    // =========================
    // GETTERS Y SETTERS
    // =========================
    public int getIdClase() {
        return idClase;
    }

    public void setIdClase(int idClase) {
        this.idClase = idClase;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    // =========================
    // TO STRING (opcional)
    // =========================
    @Override
    public String toString() {
        return "Clase{" +
                "idClase=" + idClase +
                ", nombre='" + nombre + '\'' +
                ", instructor='" + instructor + '\'' +
                ", horario='" + horario + '\'' +
                '}';
    }
}
