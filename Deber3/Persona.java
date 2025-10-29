import java.util.Scanner;

/**
 * Clase base abstracta para el sistema académico.
 */
public abstract class Persona {   
    protected static final Scanner scanner = new Scanner(System.in);
    private static int contador = 0;
    private final String id;
    private String nombre;
    private String carrera;
    private int opcion;

    /**
     * Constructor para la clase Persona.
     * @param nombre Nombre de la persona
     * @param carrera Carrera o área
     * @param opcion Opción del menú
     * @throws ValidacionException si los datos son inválidos
     */
    public Persona(String nombre, String carrera, int opcion) throws ValidacionException {
        this.id = generarId();
        setNombre(nombre);
        setCarrera(carrera);
        setOpcion(opcion);
    }

   
    /**
     * Genera un ID único para cada persona.
     */
    private String generarId() {
        contador++;
        return getClass().getSimpleName().substring(0, 1) + String.format("%03d", contador);
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCarrera() { return carrera; }
    public int getOpcion() { return opcion; }

    public void setNombre(String nombre) throws ValidacionException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ValidacionException("El nombre no puede estar vacío");
        }
        this.nombre = nombre.trim();
    }

    public void setCarrera(String carrera) throws ValidacionException {
        if (carrera == null || carrera.trim().isEmpty()) {
            throw new ValidacionException("La carrera no puede estar vacía");
        }
        this.carrera = carrera.trim();
    }

    public void setOpcion(int opcion) throws ValidacionException {
        if (opcion < 1 || opcion > 4) {
            throw new ValidacionException("Opción inválida (debe estar entre 1 y 4)");
        }
        this.opcion = opcion;
    }

 
    /**
     * Solicita y valida los datos básicos de una persona.
     * @throws ValidacionException si los datos son inválidos
     */
    protected void pedirDatos() throws ValidacionException {
        System.out.print("Ingrese nombre: ");
        setNombre(scanner.nextLine());
        System.out.print("Ingrese carrera: ");
        setCarrera(scanner.nextLine());
    }

    /**
     * Menú de opciones base.
     */
    public void menuOpciones() {
        while (true) {
            try {
                System.out.println("\nSeleccione una opción:");
                System.out.println("1. Verificar datos");
                System.out.println("2. Salir");
                System.out.print("Ingrese su opción: ");
                
                int opcion = Integer.parseInt(scanner.nextLine().trim());
                setOpcion(opcion);

                switch (opcion) {
                    case 1:
                        pedirDatos();
                        break;
                    case 2:
                        System.out.println("Saliendo...");
                        return;
                    default:
                        System.out.println("Opción inválida");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número válido");
            } catch (ValidacionException e) {
                System.out.println("Error de validación: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        }
    }
}
