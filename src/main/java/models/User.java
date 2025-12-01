package models;

import java.time.LocalDateTime;

public class User {
    private int id;
    private String nombre;
    private String password;
    private LocalDateTime ultimaFechaDeConexion;
    private boolean enLinea = false;

    public User() {}

    public User(int id, String nombre, String password, LocalDateTime ultimaFechaDeConexion, boolean enLinea) {
        this.id = id;
        this.nombre = nombre;
        this.password = password;
        this.ultimaFechaDeConexion = ultimaFechaDeConexion;
        this.enLinea = enLinea;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password == "") {
            System.out.println("la contraseña no puede ser nula");
        } else {
            this.password = password;
        }
    }

    public LocalDateTime getUltimaFechaDeConexion() {
        return ultimaFechaDeConexion;
    }

    public void setUltimaFechaDeConexion(LocalDateTime ultimaFechaDeConexion) {
        this.ultimaFechaDeConexion = ultimaFechaDeConexion;
    }

    public boolean isEnLinea() {
        return enLinea;
    }

    public void setEnLinea(boolean enLinea) {
        this.enLinea = enLinea;
    }


    public void inicioSesion() {
        this.enLinea = true;
        this.ultimaFechaDeConexion = LocalDateTime.now();
    }

    public void cerrarSesion() {
        this.enLinea = false;
        this.ultimaFechaDeConexion = LocalDateTime.now();
    }
}