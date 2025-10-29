/**
 * Clase principal del sistema académico.
 */
public class Main {
    private static Estudiante estudiante;
    private static Docente docente;

    public static void main(String[] args) {
        try {
            // Crear instancias iniciales
            estudiante = new Estudiante(
                "Ejemplo Estudiante", "Ingeniería", 1,
                "estudiante@ejemplo.com", "Primero",
                15.0, 16.0, 17.0, 18.0
            );
            
            docente = new Docente(
                "Ejemplo Docente", "Ingeniería", 1,
                "Sistemas", "Programación"
            );

            // Iniciar menú principal
            menuPrincipal();
        } catch (ValidacionException e) {
            System.out.println("Error de validación: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Cerrar recursos
            if (Persona.scanner != null) {
                Persona.scanner.close();
            }
        }
    }

    /**
     * Muestra y maneja el menú principal.
     */
    private static void menuPrincipal() {
        while (true) {
            try {
                System.out.println("\n=== Sistema Académico ===");
                System.out.println("1. Estudiante");
                System.out.println("2. Docente");
                System.out.println("3. Salir");
                System.out.print("Ingrese su opción: ");
                
                String input = Persona.scanner.nextLine().trim();
                int opcion = Integer.parseInt(input);

                switch (opcion) {
                    case 1:
                        estudiante.menuOpciones();
                        break;
                    case 2:
                        docente.menuOpciones();
                        break;
                    case 3:
                        System.out.println("¡Gracias por usar el sistema!");
                        return;
                    default:
                        System.out.println("Opción inválida");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número válido");
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        }
    }
}