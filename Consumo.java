package com.comedor;

import java.util.Date;

public class Consumo {
    private String codigoEstudiante;
    private String tipoComida;
    private double precio;
    private Date fecha;

    public Consumo() { }

    public Consumo(String codigoEstudiante, String tipoComida, double precio) {
        this.codigoEstudiante = codigoEstudiante;
        this.tipoComida = tipoComida;
        this.precio = precio;
        this.fecha = new Date();
    }

    public String getCodigoEstudiante() { return codigoEstudiante; }
    public String getTipoComida() { return tipoComida; }
    public double getPrecio() { return precio; }
    public Date getFecha() { return fecha; }

    @Override
    public String toString() {
        return "Estudiante: " + codigoEstudiante + " | Comida: " + tipoComida
                + " | Precio: S/ " + String.format("%.2f", precio) + " | Fecha: " + fecha;
    }
}
