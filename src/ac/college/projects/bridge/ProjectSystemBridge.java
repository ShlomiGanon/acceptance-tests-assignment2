package ac.college.projects.bridge;

import java.util.List;

/**
 * The business operations of the final-project management system that the acceptance
 * tests use. Every implementation (the real system, or a temporary stand-in) is reached
 * only through this interface, so the tests do not depend on how the system is built.
 */
public interface ProjectSystemBridge {

    // --- setting up the world -------------------------------------------------------

    /** Makes a student with the given ID number and year of study known to the system. */
    void registerStudent(String studentId, int yearOfStudy);

    /** Makes an academic advisor known to the system. */
    void registerAdvisor(String advisorName);

    /** The head of the projects unit approves a proposal, which publishes the project. */
    void approveProject(String projectCode);

    // --- story 1: add a project -----------------------------------------------------

    /** A proposer fills in the proposal form and confirms it. */
    SubmissionResult submitProposal(ProposalDetails details);

    /** Checks the status of a project by its code; {@code null} if the code is unknown. */
    ProjectStatus getProjectStatus(String projectCode);

    // --- story 2: register for a project --------------------------------------------

    /** A student registers a team (the ID numbers of all members) for a project with an advisor. */
    RegistrationResult registerTeam(String projectCode, List<String> studentIds, String advisorName);

    /** The ID numbers of the students registered to a project; empty if none. */
    List<String> getProjectTeam(String projectCode);

    /** The name of the advisor of a project; {@code null} if none. */
    String getProjectAdvisor(String projectCode);
}
