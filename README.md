# CRUD RRHH

Sistema de gestión de recursos humanos por consola con base de datos MySQL.

## Estructura del proyecto

```
crud-rrhh/
├── src/
│   ├── Main.java                      # Punto de entrada
│   ├── menu/
│   │   └── MenuPrincipal.java         # Menú interactivo del sistema
│   ├── modelos/
│   │   ├── Empleado.java
│   │   ├── Cargo.java
│   │   ├── Departamento.java
│   │   ├── Ciudad.java
│   │   ├── Pais.java
│   │   ├── Localizacion.java
│   │   └── Historico.java
│   ├── dao/
│   │   ├── EmpleadoDAO.java
│   │   ├── CargoDAO.java
│   │   ├── DepartamentoDAO.java
│   │   ├── CiudadDAO.java
│   │   ├── PaisDAO.java
│   │   ├── LocalizacionDAO.java
│   │   └── HistoricoDAO.java
│   └── conexion/
│       └── ConexionBD.java            # Conexión a MySQL
├── bin/                               # Clases compiladas (.class)
├── lib/
│   └── mysql-connector-j-8.3.0.jar    # Driver JDBC MySQL
├── sentencias_sql/
│   ├── sentencias.sql                 # Scripts SQL del sistema
│   └── generacion_de_datos.sql        # Datos de prueba
├── guia/
│   └── Implementación de tecnologías sockets, persistencia de datos y transacciones.pdf
└── README.md
```

## Requisitos

- Java JDK 17 o superior
- MySQL Server local
- Driver MySQL Connector/J 8.3.0 (incluido en `lib/`)

## Configuración de la base de datos

### 1. Editar credenciales

Editar credenciales en `src/conexion/ConexionBD.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/rrhh";
private static final String USER = "root";
private static final String PASSWORD = "root";
```

### 2. Ejecutar sentencias SQL

Ejecutar los scripts SQL en orden para crear la base de datos y tablas:

#### Opción A: Desde MySQL CLI

```powershell
# 1. Crear base de datos y tablas
mysql -u root -p < sentencias_sql/sentencias.sql

# 2. Insertar datos de prueba
mysql -u root -p rrhh < sentencias_sql/generacion_de_datos.sql
```

#### Opción B: Desde cliente MySQL (MySQL Workbench, DBeaver, etc.)

1. Abrir el cliente de MySQL
2. Ejecutar el contenido de `sentencias_sql/sentencias.sql`
   - Crea la base de datos `rrhh`
   - Crea las 8 tablas del sistema (paises, ciudades, localizaciones, departamentos, cargos, empleados, historico, cambios_historico)
3. Ejecutar el contenido de `sentencias_sql/generacion_de_datos.sql`
   - Inserta datos de prueba en todas las tablas
   - Estructura: 5 países → 5 ciudades → 5 localizaciones → 5 departamentos → 5 cargos → 4+ empleados

**Nota:** Los scripts deben ejecutarse en el orden indicado debido a las relaciones de clave foránea.

## Compilar

```powershell
# Compilar con el driver MySQL en el classpath
javac -cp "lib/mysql-connector-j-8.3.0.jar" -d bin src/**/*.java
```

## Ejecutar

```powershell
java -cp "bin;lib/mysql-connector-j-8.3.0.jar" Main
```

## Módulos del sistema

| Módulo | Archivo | Funcionalidad |
|--------|---------|---------------|
| Menú Principal | `MenuPrincipal.java` | Navegación entre módulos |
| Paises | `PaisDAO.java` | Gestión de países |
| Ciudades | `CiudadDAO.java` | Gestión de ciudades por país |
| Localizaciones | `LocalizacionDAO.java` | Gestión de direcciones |
| Departamentos | `DepartamentoDAO.java` | Gestión de departamentos |
| Cargos | `CargoDAO.java` | Gestión de cargos y sueldos |
| Empleados | `EmpleadoDAO.java` | CRUD completo de empleados |
| Histórico | `HistoricoDAO.java` | Registro de empleados retirados |
