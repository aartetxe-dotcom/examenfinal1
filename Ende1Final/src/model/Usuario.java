package model;

public class Usuario {

    private int idUsuario;
    private String nombre;
    private String password;
    private String rol;

    public Usuario() {}

    public Usuario(int idUsuario, String nombre, String password, String rol) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.password = password;
        this.rol = rol;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPassword() {
        return password;
    }

    public String getRol() {
        return rol;
    }
}