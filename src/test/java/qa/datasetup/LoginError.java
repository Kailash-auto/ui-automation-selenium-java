package qa.datasetup;

public enum LoginError {
    LOCKED_OUT("Sorry, this user has been locked out."),
    INVALID_CREDENTIALS("Username and password do not match");

    private final String message;

    LoginError(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}