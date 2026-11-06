package App.CustomExceptions;

public class CustomExceptions {

    // Collection of Custom Exceptions

    public class InvalidLengthException extends Exception {
        public InvalidLengthException(String message) {
            super(message);
        }
    }
    
    public class InvalidCredentialsException extends Exception {
        public InvalidCredentialsException(String message) {
            super(message);
        }
    }
    
    public class InvalidUsernameException extends Exception {
        public InvalidUsernameException(String message) {
            super(message);
        }
    }
    
    public class InvalidPasswordException extends Exception {
        public InvalidPasswordException(String message) {
            super(message);
        }
    }
}