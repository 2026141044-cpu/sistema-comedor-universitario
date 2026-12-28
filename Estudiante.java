package com.comedor;

public class Estudiante {
    private String codigo;
    private String nombre;
    private String carrera;

    public Estudiante() { }

    public Estudiante(String codigo, String nombre, String carrera) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.carrera = carrera;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCarrera() { return carrera; }

    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    @Override
    public String toString() {
        return "Código: " + codigo + " | Nombre: " + nombre + " | Carrera: " + carrera;
    }
}
