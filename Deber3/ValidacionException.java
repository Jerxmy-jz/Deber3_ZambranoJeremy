/**
 * Excepción personalizada para validación de datos.
 */
public class ValidacionException extends Exception {
    /**
     * Constructor con mensaje de error.
     * @param mensaje El mensaje de error
     */
    public ValidacionException(String mensaje) {
        super(mensaje);
    }
}