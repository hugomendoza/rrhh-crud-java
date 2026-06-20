package menu;

import dao.*;
import modelos.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class MenuPrincipal {
    // DAOs
    private static PaisDAO paisDAO = new PaisDAO();
    private static CiudadDAO ciudadDAO = new CiudadDAO();
    private static LocalizacionDAO localizacionDAO = new LocalizacionDAO();
    private static DepartamentoDAO departamentoDAO = new DepartamentoDAO();
    private static CargoDAO cargoDAO = new CargoDAO();
    private static EmpleadoDAO empleadoDAO = new EmpleadoDAO();
    
    private static Scanner scanner = new Scanner(System.in);
    private static DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    public static void mostrarMenu() {
        boolean salir = false;
        
        while (!salir) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("  SISTEMA DE GESTION DE RECURSOS HUMANOS");
            System.out.println("=".repeat(50));
            System.out.println("1. Gestion de Paises");
            System.out.println("2. Gestion de Ciudades");
            System.out.println("3. Gestion de Localizaciones");
            System.out.println("4. Gestion de Departamentos");
            System.out.println("5. Gestion de Cargos");
            System.out.println("6. Gestion de Empleados");
            System.out.println("7. Salir");
            System.out.println("=".repeat(50));
            System.out.print("Selecciona una opcion: ");
            
            int opcion = leerEntero();
            
            switch (opcion) {
                case 1:
                    menuPaises();
                    break;
                case 2:
                    menuCiudades();
                    break;
                case 3:
                    menuLocalizaciones();
                    break;
                case 4:
                    menuDepartamentos();
                    break;
                case 5:
                    menuCargos();
                    break;
                case 6:
                    menuEmpleados();
                    break;
                case 7:
                    salir = true;
                    System.out.println("\nHasta luego!");
                    break;
                default:
                    System.out.println("[ERROR] Opcion invalida. Intenta de nuevo.");
            }
        }
        
        scanner.close();
    }
    
    // ==================== MENU PAISES ====================
    private static void menuPaises() {
        System.out.println("\n--- GESTION DE PAISES ---");
        System.out.print("Ingresa el nombre del pais: ");
        String nombrePais = scanner.nextLine();
        
        Pais pais = new Pais(0, nombrePais);
        boolean exito = paisDAO.insertarPais(pais);
        
        if (exito) {
            System.out.println("[OK] Pais insertado correctamente.");
        } else {
            System.out.println("[ERROR] Error al insertar el pais.");
        }
    }
    
    // ==================== MENU CIUDADES ====================
    private static void menuCiudades() {
        System.out.println("\n--- GESTION DE CIUDADES ---");
        System.out.print("Ingresa el nombre de la ciudad: ");
        String nombreCiudad = scanner.nextLine();
        
        System.out.print("Ingresa el ID del pais: ");
        int paisId = leerEntero();
        
        if (!paisDAO.paisExiste(paisId)) {
            System.out.println("[ERROR] El pais especificado no existe.");
            return;
        }
        
        Ciudad ciudad = new Ciudad(0, nombreCiudad, paisId);
        boolean exito = ciudadDAO.insertarCiudad(ciudad);
        
        if (exito) {
            System.out.println("[OK] Ciudad insertada correctamente.");
        } else {
            System.out.println("[ERROR] Error al insertar la ciudad.");
        }
    }
    
    // ==================== MENU LOCALIZACIONES ====================
    private static void menuLocalizaciones() {
        System.out.println("\n--- GESTION DE LOCALIZACIONES ---");
        System.out.print("Ingresa la direccion: ");
        String direccion = scanner.nextLine();
        
        System.out.print("Ingresa el ID de la ciudad: ");
        int ciudadId = leerEntero();
        
        if (!ciudadDAO.ciudadExiste(ciudadId)) {
            System.out.println("[ERROR] La ciudad especificada no existe.");
            return;
        }
        
        Localizacion localizacion = new Localizacion(0, direccion, ciudadId);
        boolean exito = localizacionDAO.insertarLocalizacion(localizacion);
        
        if (exito) {
            System.out.println("[OK] Localizacion insertada correctamente.");
        } else {
            System.out.println("[ERROR] Error al insertar la localizacion.");
        }
    }
    
    // ==================== MENU DEPARTAMENTOS ====================
    private static void menuDepartamentos() {
        System.out.println("\n--- GESTION DE DEPARTAMENTOS ---");
        System.out.print("Ingresa el nombre del departamento: ");
        String nombreDepto = scanner.nextLine();
        
        System.out.print("Ingresa el ID de la localizacion: ");
        int localizacionId = leerEntero();
        
        if (!localizacionDAO.localizacionExiste(localizacionId)) {
            System.out.println("[ERROR] La localizacion especificada no existe.");
            return;
        }
        
        Departamento departamento = new Departamento(0, nombreDepto, localizacionId);
        boolean exito = departamentoDAO.insertarDepartamento(departamento);
        
        if (exito) {
            System.out.println("[OK] Departamento insertado correctamente.");
        } else {
            System.out.println("[ERROR] Error al insertar el departamento.");
        }
    }
    
    // ==================== MENU CARGOS ====================
    private static void menuCargos() {
        System.out.println("\n--- GESTION DE CARGOS ---");
        System.out.print("Ingresa el nombre del cargo: ");
        String nombreCargo = scanner.nextLine();
        
        System.out.print("Ingresa el sueldo minimo: ");
        double sueldoMinimo = leerDouble();
        
        System.out.print("Ingresa el sueldo maximo: ");
        double sueldoMaximo = leerDouble();
        
        if (sueldoMinimo > sueldoMaximo) {
            System.out.println("[ERROR] El sueldo minimo no puede ser mayor que el maximo.");
            return;
        }
        
        Cargo cargo = new Cargo(0, nombreCargo, sueldoMinimo, sueldoMaximo);
        boolean exito = cargoDAO.insertarCargo(cargo);
        
        if (exito) {
            System.out.println("[OK] Cargo insertado correctamente.");
        } else {
            System.out.println("[ERROR] Error al insertar el cargo.");
        }
    }
    
    // ==================== MENU EMPLEADOS ====================
    private static void menuEmpleados() {
        boolean salir = false;
        
        while (!salir) {
            System.out.println("\n--- GESTION DE EMPLEADOS ---");
            System.out.println("1. Insertar empleado");
            System.out.println("2. Consultar empleado");
            System.out.println("3. Actualizar empleado");
            System.out.println("4. Retirar empleado");
            System.out.println("5. Cambiar localizacion y ciudad del departamento");
            System.out.println("6. Volver");
            System.out.print("Selecciona una opcion: ");
            
            int opcion = leerEntero();
            
            switch (opcion) {
                case 1:
                    insertarEmpleado();
                    break;
                case 2:
                    consultarEmpleado();
                    break;
                case 3:
                    actualizarEmpleado();
                    break;
                case 4:
                    retirarEmpleado();
                    break;
                case 5:
                    cambiarLocalizacionCiudadDepartamentoEmpleado();
                    break;
                case 6:
                    salir = true;
                    break;
                default:
                    System.out.println("[ERROR] Opcion invalida.");
            }
        }
    }
    
    // ==================== EMPLEADO: INSERT ====================
    private static void insertarEmpleado() {
        System.out.println("\n--- INSERTAR NUEVO EMPLEADO ---");
        
        try {
            System.out.print("Primer nombre: ");
            String primerNombre = scanner.nextLine();
            
            System.out.print("Segundo nombre: ");
            String segundoNombre = scanner.nextLine();
            
            System.out.print("Email: ");
            String email = scanner.nextLine();
            
            System.out.print("Fecha de nacimiento (yyyy-MM-dd): ");
            String fechaStr = scanner.nextLine();
            LocalDate fechaNacimiento = LocalDate.parse(fechaStr, formato);
            
            System.out.print("Sueldo: ");
            double sueldo = leerDouble();
            
            System.out.print("Comision: ");
            int comision = leerEntero();
            
            System.out.print("ID del cargo: ");
            int cargoId = leerEntero();
            if (!cargoDAO.cargoExiste(cargoId)) {
                System.out.println("[ERROR] El cargo especificado no existe.");
                return;
            }
            
            System.out.print("ID del departamento: ");
            int deptoId = leerEntero();
            if (!departamentoDAO.departamentoExiste(deptoId)) {
                System.out.println("[ERROR] El departamento especificado no existe.");
                return;
            }
            
            System.out.print("ID del gerente (0 si no tiene): ");
            int gerenteId = leerEntero();
            
            Empleado nuevoEmpleado = new Empleado(
                0,
                primerNombre,
                segundoNombre,
                email,
                fechaNacimiento,
                sueldo,
                comision,
                cargoId,
                deptoId,
                gerenteId
            );
            
            boolean exito = empleadoDAO.insertarEmpleado(nuevoEmpleado);
            
            if (exito) {
                System.out.println("\n[OK] Empleado insertado correctamente.");
            } else {
                System.out.println("\n[ERROR] Error al insertar el empleado.");
            }
            
        } catch (Exception e) {
            System.out.println("[ERROR] " + e.getMessage());
            limpiarScanner();
        }
    }
    
    // ==================== EMPLEADO: SELECT ====================
    private static void consultarEmpleado() {
        System.out.println("\n--- CONSULTAR EMPLEADO ---");
        
        System.out.print("Ingresa el ID del empleado: ");
        int id = leerEntero();
        
        consultarEmpleadoPorId(id);
    }
    
    private static void consultarEmpleadoPorId(int id) {
        Empleado empleado = empleadoDAO.obtenerEmpleadoPorId(id);
        
        if (empleado != null) {
            mostrarDetallesEmpleado(empleado);
        } else {
            System.out.println("[ERROR] Empleado no encontrado.");
        }
    }
    
    // ==================== EMPLEADO: UPDATE ====================
    private static void actualizarEmpleado() {
        System.out.println("\n--- ACTUALIZAR EMPLEADO ---");
        
        System.out.print("Ingresa el ID del empleado a actualizar: ");
        int id = leerEntero();
        
        Empleado empleado = empleadoDAO.obtenerEmpleadoPorId(id);
        
        if (empleado == null) {
            System.out.println("[ERROR] Empleado no encontrado.");
            return;
        }
        
        System.out.println("\nDatos actuales:");
        mostrarDetallesEmpleado(empleado);
        
        System.out.println("\nIngresa los nuevos datos (presiona Enter para mantener el valor actual):");
        
        try {
            System.out.print("Nuevo primer nombre [" + empleado.getPrimerNombre() + "]: ");
            String nuevoNombre = scanner.nextLine();
            if (!nuevoNombre.isEmpty()) {
                empleado.setPrimerNombre(nuevoNombre);
            }
            
            System.out.print("Nuevo segundo nombre [" + empleado.getSegundoNombre() + "]: ");
            String nuevoSegundoNombre = scanner.nextLine();
            if (!nuevoSegundoNombre.isEmpty()) {
                empleado.setSegundoNombre(nuevoSegundoNombre);
            }
            
            System.out.print("Nuevo email [" + empleado.getEmail() + "]: ");
            String nuevoEmail = scanner.nextLine();
            if (!nuevoEmail.isEmpty()) {
                empleado.setEmail(nuevoEmail);
            }
            
            System.out.print("Nuevo sueldo [" + empleado.getSueldo() + "]: ");
            String sueldoStr = scanner.nextLine();
            if (!sueldoStr.isEmpty()) {
                empleado.setSueldo(Double.parseDouble(sueldoStr));
            }
            
            System.out.print("Nueva comision [" + empleado.getComision() + "]: ");
            String comisionStr = scanner.nextLine();
            if (!comisionStr.isEmpty()) {
                empleado.setComision(Integer.parseInt(comisionStr));
            }
            
            System.out.print("Nuevo ID departamento [" + empleado.getDeptoId() + "]: ");
            String deptoStr = scanner.nextLine();
            if (!deptoStr.isEmpty()) {
                int nuevoDeptoId = Integer.parseInt(deptoStr);
                if (departamentoDAO.departamentoExiste(nuevoDeptoId)) {
                    empleado.setDeptoId(nuevoDeptoId);
                } else {
                    System.out.println("[WARNING] Departamento no existe. Se mantiene el anterior.");
                }
            }
            
            boolean exito = empleadoDAO.actualizarEmpleado(empleado);
            
            if (exito) {
                System.out.println("\n[OK] Empleado actualizado correctamente.");
            } else {
                System.out.println("\n[ERROR] Error al actualizar el empleado.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Valor numerico invalido.");
            limpiarScanner();
        }
    }
    
    // ==================== EMPLEADO: RETIRAR ====================
    private static void retirarEmpleado() {
        System.out.println("\n--- RETIRAR EMPLEADO ---");
        System.out.println("[WARNING] Esta accion insertara el empleado en HISTORICO y lo eliminara de EMPLEADOS.");
        
        System.out.print("Ingresa el ID del empleado a retirar: ");
        int id = leerEntero();
        
        Empleado empleado = empleadoDAO.obtenerEmpleadoPorId(id);
        
        if (empleado == null) {
            System.out.println("[ERROR] Empleado no encontrado.");
            return;
        }
        
        System.out.println("\nDatos del empleado a retirar:");
        mostrarDetallesEmpleado(empleado);
        
        System.out.print("\nEstas seguro de que deseas retirar este empleado? (s/n): ");
        String confirmacion = scanner.nextLine();
        
        if (confirmacion.equalsIgnoreCase("s")) {
            boolean exito = empleadoDAO.eliminarEmpleado(id);
            
            if (exito) {
                System.out.println("\n[OK] Empleado retirado, registrado en el historico y eliminado de empleados.");
            } else {
                System.out.println("\n[ERROR] Error al retirar el empleado.");
            }
        } else {
            System.out.println("\n[ERROR] Operacion cancelada.");
        }
    }
    
    // ==================== EMPLEADO: CAMBIO LOCALIZACION Y CIUDAD ====================
    private static void cambiarLocalizacionCiudadDepartamentoEmpleado() {
        System.out.println("\n--- CAMBIAR LOCALIZACION Y CIUDAD DEL DEPARTAMENTO DEL EMPLEADO ---");
        
        System.out.print("Ingresa el ID del empleado: ");
        int id = leerEntero();
        
        Empleado empleado = empleadoDAO.obtenerEmpleadoPorId(id);
        
        if (empleado == null) {
            System.out.println("[ERROR] Empleado no encontrado.");
            return;
        }
        
        Departamento departamento = departamentoDAO.obtenerDepartamentoPorId(empleado.getDeptoId());
        
        if (departamento == null) {
            System.out.println("[ERROR] Departamento no encontrado.");
            return;
        }
        
        Localizacion localizacion = localizacionDAO.obtenerLocalizacionPorId(departamento.getLocalizacionId());
        
        if (localizacion == null) {
            System.out.println("[ERROR] Localizacion no encontrada.");
            return;
        }
        
        System.out.println("\nDepartamento actual:");
        System.out.println("ID: " + departamento.getId());
        System.out.println("Nombre: " + departamento.getNombre());
        System.out.println("Localizacion ID: " + localizacion.getId());
        System.out.println("Direccion actual: " + localizacion.getDireccion());
        System.out.println("Ciudad ID actual: " + localizacion.getCiudadId());
        
        System.out.print("Nueva direccion [" + localizacion.getDireccion() + "]: ");
        String nuevaDireccion = scanner.nextLine();
        if (nuevaDireccion.isEmpty()) {
            nuevaDireccion = localizacion.getDireccion();
        }
        
        System.out.print("Nuevo ID de ciudad [" + localizacion.getCiudadId() + "]: ");
        int nuevaCiudadId = leerEntero();
        
        if (!ciudadDAO.ciudadExiste(nuevaCiudadId)) {
            System.out.println("[ERROR] La ciudad especificada no existe.");
            return;
        }
        
        localizacion.setDireccion(nuevaDireccion);
        localizacion.setCiudadId(nuevaCiudadId);
        
        boolean exito = localizacionDAO.actualizarLocalizacion(localizacion);
        
        if (exito) {
            System.out.println("\n[OK] Localizacion y ciudad del departamento actualizadas.");
            consultarEmpleadoPorId(id);
        } else {
            System.out.println("\n[ERROR] Error al actualizar la localizacion y ciudad.");
        }
    }
    
    // ==================== UTILIDADES ====================
    private static void mostrarDetallesEmpleado(Empleado empleado) {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("ID: " + empleado.getId());
        System.out.println("Nombre: " + empleado.getPrimerNombre() + " " + empleado.getSegundoNombre());
        System.out.println("Email: " + empleado.getEmail());
        System.out.println("Fecha de Nacimiento: " + empleado.getFechaNacimiento());
        System.out.println("Sueldo: $" + String.format("%.2f", empleado.getSueldo()));
        System.out.println("Comision: " + empleado.getComision() + "%");
        System.out.println("Cargo ID: " + empleado.getCargoId());
        System.out.println("Departamento ID: " + empleado.getDeptoId());
        System.out.println("Gerente ID: " + (empleado.getGerenteId() > 0 ? empleado.getGerenteId() : "Sin gerente"));
        System.out.println("-".repeat(50));
    }
    
    private static int leerEntero() {
        try {
            int valor = Integer.parseInt(scanner.nextLine());
            return valor;
        } catch (NumberFormatException e) {
            System.out.print("[ERROR] Debes ingresar un numero. Intenta de nuevo: ");
            return leerEntero();
        }
    }
    
    private static double leerDouble() {
        try {
            double valor = Double.parseDouble(scanner.nextLine());
            return valor;
        } catch (NumberFormatException e) {
            System.out.print("[ERROR] Debes ingresar un numero decimal. Intenta de nuevo: ");
            return leerDouble();
        }
    }
    
    private static void limpiarScanner() {
        scanner.nextLine();
    }
}