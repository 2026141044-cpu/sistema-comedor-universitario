package com.comedor;

import org.neodatis.odb.ODB;
import org.neodatis.odb.ODBFactory;

public class ConexionBD {
    private static final String ARCHIVO_BD = "comedor.neo";

    public static ODB abrir() {
        return ODBFactory.open(ARCHIVO_BD);
    }

    private ConexionBD() { }
}
