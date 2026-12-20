package ac.college.projects.bridge;

/** The answer a student gets after confirming a team registration. */
public final class RegistrationResult {

    private final boolean successful;
    private final String accessCode;
    private final RegistrationFailureReason failureReason;
    private final String message;

    private RegistrationResult(boolean successful, String accessCode,
                               RegistrationFailureReason failureReason, String message) {
        this.successful = successful;
        this.accessCode = accessCode;
        this.failureReason = failureReason;
        this.message = message;
    }

    public static RegistrationResult success(String accessCode) {
        return new RegistrationResult(true, accessCode, null, null);
    }

    public static RegistrationResult failure(RegistrationFailureReason reason, String message) {
        return new RegistrationResult(false, null, reason, message);
    }

    public boolean successful() { return successful; }

    /** The code for opening the project site, or {@code null} on failure. */
    public String accessCode() { return accessCode; }

    /** Why the registration failed, or {@code null} on success. */
    public RegistrationFailureReason failureReason() { return failureReason; }

    /** The failure message shown to the student, or {@code null} on success. */
    public String message() { return message; }

    @Override
    public String toString() {
        return successful ? "success, access code " + accessCode : "failure " + failureReason + ": " + message;
    }
}
