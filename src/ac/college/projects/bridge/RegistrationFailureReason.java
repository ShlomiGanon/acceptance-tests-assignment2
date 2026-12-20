package ac.college.projects.bridge;

/** Why a team could not register for a project. */
public enum RegistrationFailureReason {
    PROJECT_NOT_FOUND,
    PROJECT_NOT_APPROVED,
    TOO_MANY_STUDENTS,
    STUDENT_NOT_ELIGIBLE,
    STUDENT_ALREADY_IN_PROJECT,
    ADVISOR_NOT_FOUND,
    ADVISOR_QUOTA_EXCEEDED,
    /** Any other reason; the result's message explains it. */
    OTHER
}
