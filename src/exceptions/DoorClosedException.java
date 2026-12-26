package exceptions;

public class DoorClosedException extends Exception {
    @Override
    public String getMessage() {
        return "Но дверь так и не открылась.";
    }
}
