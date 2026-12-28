package com.comedor;

import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.HashMap;
import org.junit.Test;

public class PruebasSistema {

    @Test
    public void estudianteGuardaSusDatos() {
        Estudiante e = new Estudiante("E001", "Ana Torres", "Ingeniería");
        assertEquals("E001", e.getCodigo());
        assertEquals("Ana Torres", e.getNombre());
        assertEquals("Ingeniería", e.getCarrera());
    }

    @Test
    public void arrayListAlmacenaVariosEstudiantes() {
        ArrayList<Estudiante> lista = new ArrayList<Estudiante>();
        lista.add(new Estudiante("E001", "Ana", "Sistemas"));
        lista.add(new Estudiante("E002", "Luis", "Civil"));
        assertEquals(2, lista.size());
    }

    @Test
    public void hashMapPermiteBuscarPorCodigo() {
        HashMap<String, Estudiante> mapa = new HashMap<String, Estudiante>();
        Estudiante e = new Estudiante("E003", "Rosa", "Industrial");
        mapa.put(e.getCodigo(), e);
        assertEquals("Rosa", mapa.get("E003").getNombre());
    }

    @Test
    public void consumoConservaPrecio() {
        Consumo c = new Consumo("E001", "Almuerzo", 8.50);
        assertEquals(8.50, c.getPrecio(), 0.001);
    }

    @Test
    public void pagoConservaMonto() {
        Pago p = new Pago("E001", 20.00, "Recarga");
        assertEquals(20.00, p.getMonto(), 0.001);
    }
}
