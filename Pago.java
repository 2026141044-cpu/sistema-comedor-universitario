package com.comedor;

import java.util.Date;

public class Pago {
    private String codigoEstudiante;
    private double monto;
    private String concepto;
    private Date fecha;

    public Pago() { }

    public Pago(String codigoEstudiante, double monto, String concepto) {
        this.codigoEstudiante = codigoEstudiante;
        this.monto = monto;
        this.concepto = concepto;
        this.fecha = new Date();
    }

    public String getCodigoEstudiante() { return codigoEstudiante; }
    public double getMonto() { return monto; }
    public String getConcepto() { return concepto; }
    public Date getFecha() { return fecha; }

    @Override
    public String toString() {
        return "Estudiante: " + codigoEstudiante + " | Monto: S/ "
                + String.format("%.2f", monto) + " | Concepto: " + concepto + " | Fecha: " + fecha;
    }
}
