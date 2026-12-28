package com.comedor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

import org.neodatis.odb.ODB;
import org.neodatis.odb.Objects;

public class SistemaComedor {
    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            switch (opcion) {
                case 1: registrarEstudiante(); break;
                case 2: listarEstudiantes(); break;
                case 3: buscarEstudiante(); break;
                case 4: registrarConsumo(); break;
                case 5: listarConsumos(); break;
                case 6: registrarPago(); break;
                case 7: consultarPagos(); break;
                case 8: mostrarReporte(); break;
                case 9: System.out.println("Gracias por utilizar el sistema."); break;
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 9);
    }

    private static void mostrarMenu() {
        System.out.println("\n===== SISTEMA DE COMEDOR UNIVERSITARIO =====");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Listar estudiantes");
        System.out.println("3. Buscar estudiante");
        System.out.println("4. Registrar consumo");
        System.out.println("5. Listar consumos");
        System.out.println("6. Registrar pago");
        System.out.println("7. Consultar pagos");
        System.out.println("8. Reporte general");
        System.out.println("9. Salir");
    }

    private static void registrarEstudiante() {
        String codigo = leerTexto("Código: ");
        if (buscarPorCodigo(codigo) != null) {
            System.out.println("Ya existe un estudiante con ese código.");
            return;
        }
        String nombre = leerTexto("Nombre completo: ");
        String carrera = leerTexto("Carrera: ");
        ODB odb = ConexionBD.abrir();
        try {
            odb.store(new Estudiante(codigo, nombre, carrera));
            System.out.println("Estudiante registrado correctamente.");
        } finally { odb.close(); }
    }

    private static Estudiante buscarPorCodigo(String codigo) {
        ODB odb = ConexionBD.abrir();
        try {
            Objects<Estudiante> objetos = odb.getObjects(Estudiante.class);
            while (objetos.hasNext()) {
                Estudiante e = objetos.next();
                if (e.getCodigo() != null && e.getCodigo().equalsIgnoreCase(codigo)) return e;
            }
            return null;
        } finally { odb.close(); }
    }

    private static void listarEstudiantes() {
        ODB odb = ConexionBD.abrir();
        try {
            Objects<Estudiante> objetos = odb.getObjects(Estudiante.class);
            List<Estudiante> lista = new ArrayList<Estudiante>();
            HashMap<String, Estudiante> indice = new HashMap<String, Estudiante>();
            while (objetos.hasNext()) {
                Estudiante e = objetos.next();
                lista.add(e);
                indice.put(e.getCodigo(), e);
            }
            if (lista.isEmpty()) System.out.println("No hay estudiantes registrados.");
            for (Estudiante e : lista) System.out.println(e);
            System.out.println("Total de estudiantes: " + indice.size());
        } finally { odb.close(); }
    }

    private static void buscarEstudiante() {
        String codigo = leerTexto("Ingrese el código: ");
        Estudiante e = buscarPorCodigo(codigo);
        System.out.println(e == null ? "No se encontró el estudiante." : e);
    }

    private static void registrarConsumo() {
        String codigo = leerTexto("Código del estudiante: ");
        if (buscarPorCodigo(codigo) == null) {
            System.out.println("Primero debe registrar al estudiante.");
            return;
        }
        String comida = leerTexto("Tipo de comida (desayuno/almuerzo/cena): ");
        double precio = leerDecimalPositivo("Precio (S/): ");
        ODB odb = ConexionBD.abrir();
        try {
            odb.store(new Consumo(codigo, comida, precio));
            System.out.println("Consumo registrado.");
        } finally { odb.close(); }
    }

    private static void listarConsumos() {
        ODB odb = ConexionBD.abrir();
        try {
            Objects<Consumo> objetos = odb.getObjects(Consumo.class);
            int total = 0;
            while (objetos.hasNext()) { System.out.println(objetos.next()); total++; }
            if (total == 0) System.out.println("No hay consumos registrados.");
            System.out.println("Total de consumos: " + total);
        } finally { odb.close(); }
    }

    private static void registrarPago() {
        String codigo = leerTexto("Código del estudiante: ");
        if (buscarPorCodigo(codigo) == null) {
            System.out.println("Primero debe registrar al estudiante.");
            return;
        }
        double monto = leerDecimalPositivo("Monto pagado (S/): ");
        String concepto = leerTexto("Concepto del pago: ");
        ODB odb = ConexionBD.abrir();
        try {
            odb.store(new Pago(codigo, monto, concepto));
            System.out.println("Pago registrado.");
        } finally { odb.close(); }
    }

    private static void consultarPagos() {
        String codigo = leerTexto("Código del estudiante: ");
        ODB odb = ConexionBD.abrir();
        try {
            Objects<Pago> objetos = odb.getObjects(Pago.class);
            int total = 0;
            double suma = 0;
            while (objetos.hasNext()) {
                Pago p = objetos.next();
                if (p.getCodigoEstudiante().equalsIgnoreCase(codigo)) {
                    System.out.println(p);
                    total++;
                    suma += p.getMonto();
                }
            }
            if (total == 0) System.out.println("No hay pagos para ese estudiante.");
            System.out.println("Cantidad de pagos: " + total + " | Total abonado: S/ " + String.format("%.2f", suma));
        } finally { odb.close(); }
    }

    private static void mostrarReporte() {
        ODB odb = ConexionBD.abrir();
        try {
            Objects<Estudiante> estudiantes = odb.getObjects(Estudiante.class);
            Objects<Consumo> consumos = odb.getObjects(Consumo.class);
            Objects<Pago> pagos = odb.getObjects(Pago.class);
            int ne = 0, nc = 0, np = 0;
            double totalConsumos = 0, totalPagos = 0;
            while (estudiantes.hasNext()) { estudiantes.next(); ne++; }
            while (consumos.hasNext()) { totalConsumos += consumos.next().getPrecio(); nc++; }
            while (pagos.hasNext()) { totalPagos += pagos.next().getMonto(); np++; }
            System.out.println("\n===== REPORTE GENERAL =====");
            System.out.println("Estudiantes registrados: " + ne);
            System.out.println("Consumos registrados: " + nc);
            System.out.println("Valor acumulado de consumos: S/ " + String.format("%.2f", totalConsumos));
            System.out.println("Pagos registrados: " + np);
            System.out.println("Total recaudado: S/ " + String.format("%.2f", totalPagos));
        } finally { odb.close(); }
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return SC.nextLine().trim();
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try { return Integer.parseInt(leerTexto(mensaje)); }
            catch (NumberFormatException ex) { System.out.println("Ingrese un número entero."); }
        }
    }

    private static double leerDecimalPositivo(String mensaje) {
        while (true) {
            try {
                double valor = Double.parseDouble(leerTexto(mensaje).replace(",", "."));
                if (valor > 0) return valor;
            } catch (NumberFormatException ex) { /* se muestra el mensaje inferior */ }
            System.out.println("Ingrese un monto numérico mayor que cero.");
        }
    }
}
