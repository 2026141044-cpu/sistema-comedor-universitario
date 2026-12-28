# Sistema de Control de Comedor Universitario

Proyecto académico de consola desarrollado en Java, con persistencia de datos mediante NeoDatis ODB.

## Requisitos
- JDK 8 o superior.
- Eclipse IDE con soporte Maven (m2e).
- Conexión a Internet la primera vez para descargar las dependencias Maven.

## Importar en Eclipse
1. Descomprime la carpeta `SistemaComedorUniversitario`.
2. En Eclipse selecciona **File > Import**.
3. Elige **Maven > Existing Maven Projects** y pulsa **Next**.
4. En **Root Directory**, selecciona la carpeta descomprimida.
5. Marca el `pom.xml` detectado y pulsa **Finish**.
6. Si aparece un aviso de dependencias, clic derecho al proyecto > **Maven > Update Project**.

## Ejecutar
1. Abre `src/main/java/com/comedor/SistemaComedor.java`.
2. Clic derecho dentro del archivo > **Run As > Java Application**.
3. Elige una opción del menú.
4. La base de datos `comedor.neo` se crea en el directorio de ejecución al guardar el primer registro.

## Funciones
- Registrar, listar y buscar estudiantes.
- Registrar y listar consumos.
- Registrar y consultar pagos por estudiante.
- Mostrar un reporte general.
- Almacenamiento persistente con NeoDatis.

## Estructuras de datos
- `ArrayList`: reúne los estudiantes recuperados de la base de datos.
- `HashMap`: crea un índice temporal por código para organizar/buscar estudiantes.

## Pruebas
La clase `PruebasSistema` contiene cinco pruebas JUnit para validar los datos de las clases y el uso de las estructuras de datos.
En Eclipse: clic derecho al proyecto > **Run As > JUnit Test**.

## Git
Desde la carpeta del proyecto se puede inicializar el repositorio:
```bash
git init
git add .
git commit -m "Primer avance del sistema de comedor"
```

## Nota
NeoDatis es una biblioteca antigua. Si Maven no logra descargar la dependencia, comprueba la conexión y que Eclipse tenga Maven habilitado. El código usa la API clásica de NeoDatis.
