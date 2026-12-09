package br.com.condoconnect.exception;

/**
 * Exception thrown when a requested resource cannot be found.
 *
 * This exception can be reused across all application entities,
 * such as Condominium, User, Role and other resources.
 */
public class ResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Creates a resource not found exception with a specific message.
     *
     * @param message description of the resource that was not found
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}