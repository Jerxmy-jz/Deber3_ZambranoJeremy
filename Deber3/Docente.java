/**
 * Clase que representa a un docente en el sistema.
 */
public class Docente extends Persona {
    private String departamento;
    private String asignatura;

    /**
     * Constructor para la clase Docente.
     * @throws ValidacionException si los datos son inválidos
     */
    public Docente(String nombre, String carrera, int opcion, 
                  String departamento, String asignatura) throws ValidacionException {
        super(nombre, carrera, opcion);
        setDepartamento(departamento);
        setAsignatura(asignatura);
    }

    // Getters
    public String getDepartamento() { return departamento; }
    public String getAsignatura() { return asignatura; }

    /**
     * Valida y establece el departamento.
     * @throws ValidacionException si el departamento es inválido
     */
    public void setDepartamento(String departamento) throws ValidacionException {
        if (departamento == null || departamento.trim().isEmpty()) {
            throw new ValidacionException("El departamento no puede estar vacío");
        }
        this.departamento = departamento.trim();
    }

    /**
     * Valida y establece la asignatura.
     * @throws ValidacionException si la asignatura es inválida
     */
    public void setAsignatura(String asignatura) throws ValidacionException {
        if (asignatura == null || asignatura.trim().isEmpty()) {
            throw new ValidacionException("La asignatura no puede estar vacía");
        }
        this.asignatura = asignatura.trim();
    }


    @Override
    protected void pedirDatos() throws ValidacionException {
        super.pedirDatos();
        System.out.println("--- Datos del docente ---");
        
        System.out.print("Ingrese departamento: ");
        setDepartamento(scanner.nextLine());
        
        System.out.print("Ingrese asignatura: ");
        setAsignatura(scanner.nextLine());
    }

    @Override
    public void menuOpciones() {
        while (true) {
            try {
                System.out.println("\nMenú de Docente");
                System.out.println("1. Verificar datos");
                System.out.println("2. Mostrar datos");
                System.out.println("3. Salir");
                System.out.print("Ingrese su opción: ");
                
                int opcion = Integer.parseInt(scanner.nextLine().trim());
                setOpcion(opcion);

                switch (opcion) {
                    case 1:
                        pedirDatos();
                        break;
                    case 2:
                        mostrarDatos();
                        break;
                    case 3:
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

    /**
     * Muestra los datos del docente.
     */
    private void mostrarDatos() {
        System.out.println("\nDatos del Docente:");
        System.out.println("ID: " + getId());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Carrera: " + getCarrera());
        System.out.println("Departamento: " + getDepartamento());
        System.out.println("Asignatura: " + getAsignatura());
    }
}
