
/**
 * Clase que representa a un estudiante en el sistema.
 */
public class Estudiante extends Persona {
    private String correo;
    private String semestre;
    private double notaDeberes;
    private double notaExamen;
    private double notaProyecto;
    private double notaPrueba;
    private double notaFinal;

    /**
     * Constructor para la clase Estudiante.
     * @throws ValidacionException si los datos son inválidos
     */
    public Estudiante(String nombre, String carrera, int opcion, 
                     String correo, String semestre, double notaDeberes,
                     double notaExamen, double notaProyecto, 
                     double notaPrueba) throws ValidacionException {
        super(nombre, carrera, opcion);
        setCorreo(correo);
        setSemestre(semestre);
        setNotaDeberes(notaDeberes);
        setNotaExamen(notaExamen);
        setNotaProyecto(notaProyecto);
        setNotaPrueba(notaPrueba);
        this.notaFinal = calcularNotaFinal();
    }

    /**
     * Calcula la nota final como promedio de todas las notas.
     */
    private double calcularNotaFinal() {
        return (notaDeberes + notaExamen + notaProyecto + notaPrueba) / 4.0;
    }

    // Getters
    public String getCorreo() { return correo; }
    public String getSemestre() { return semestre; }
    public double getNotaDeberes() { return notaDeberes; }
    public double getNotaExamen() { return notaExamen; }
    public double getNotaProyecto() { return notaProyecto; }
    public double getNotaPrueba() { return notaPrueba; }
    public double getNotaFinal() { return notaFinal; }

    /**
     * Valida y establece el correo.
     * @throws ValidacionException si el correo es inválido
     */
    public void setCorreo(String correo) throws ValidacionException {
        if (correo == null || correo.trim().isEmpty()) {
            throw new ValidacionException("El correo no puede estar vacío");
        }
        if (!correo.contains("@")) {
            throw new ValidacionException("El correo debe contener @");
        }
        this.correo = correo.trim();
    }

    /**
     * Valida y establece el semestre.
     * @throws ValidacionException si el semestre es inválido
     */
    public void setSemestre(String semestre) throws ValidacionException {
        if (semestre == null || semestre.trim().isEmpty()) {
            throw new ValidacionException("El semestre no puede estar vacío");
        }
        this.semestre = semestre.trim();
    }

    /**
     * Valida y establece la nota de deberes.
     * @throws ValidacionException si la nota es inválida
     */
    public void setNotaDeberes(double nota) throws ValidacionException {
        validarNota(nota);
        this.notaDeberes = nota;
    }

    public void setNotaExamen(double nota) throws ValidacionException {
        validarNota(nota);
        this.notaExamen = nota;
    }

    public void setNotaProyecto(double nota) throws ValidacionException {
        validarNota(nota);
        this.notaProyecto = nota;
    }

    public void setNotaPrueba(double nota) throws ValidacionException {
        validarNota(nota);
        this.notaPrueba = nota;
    }

    /**
     * Valida que una nota esté en el rango válido.
     * @throws ValidacionException si la nota está fuera del rango [0,20]
     */
    private void validarNota(double nota) throws ValidacionException {
        if (nota < 0 || nota > 20) {
            throw new ValidacionException("La nota debe estar entre 0 y 20");
        }
    }

  
    @Override
    protected void pedirDatos() throws ValidacionException {
        super.pedirDatos();
        System.out.println("--- Datos del estudiante ---");
        
        System.out.print("Ingrese correo: ");
        setCorreo(scanner.nextLine());
        
        System.out.print("Ingrese semestre: ");
        setSemestre(scanner.nextLine());
        
        setNotaDeberes(leerNota("Ingrese nota de deberes: "));
        setNotaExamen(leerNota("Ingrese nota de examen: "));
        setNotaProyecto(leerNota("Ingrese nota de proyecto: "));
        setNotaPrueba(leerNota("Ingrese nota de prueba: "));
        
        this.notaFinal = calcularNotaFinal();
    }

    /**
     * Lee y valida una nota.
     * @throws ValidacionException si la nota es inválida
     */
    private double leerNota(String mensaje) throws ValidacionException {
        while (true) {
            System.out.print(mensaje);
            try {
                double nota = Double.parseDouble(scanner.nextLine().trim());
                validarNota(nota);
                return nota;
            } catch (NumberFormatException e) {
                throw new ValidacionException("Debe ingresar un número válido");
            }
        }
    }

    @Override
    public void menuOpciones() {
        while (true) {
            try {
                System.out.println("\nMenú de Estudiante");
                System.out.println("1. Verificar datos");
                System.out.println("2. Mostrar datos");
                System.out.println("3. Calcular nota final");
                System.out.println("4. Salir");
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
                        System.out.printf("Nota final: %.2f%n", getNotaFinal());
                        break;
                    case 4:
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
     * Muestra los datos del estudiante.
     */
    private void mostrarDatos() {
        System.out.println("\nDatos del Estudiante:");
        System.out.println("ID: " + getId());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Carrera: " + getCarrera());
        System.out.println("Correo: " + getCorreo());
        System.out.println("Semestre: " + getSemestre());
        System.out.printf("Nota Final: %.2f%n", getNotaFinal());
    }
}

