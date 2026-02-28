package ada.pi.fase3;

public class EntityNotFoundException extends RuntimeException{
    public EntityNotFoundException() {
        super("Que no hay entidad!!!");
    }

    public EntityNotFoundException(String message) {
        super(message);
    }

    public EntityNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
