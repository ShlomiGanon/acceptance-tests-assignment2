package ac.college.projects.bridge;

import java.util.List;

/**
 * TEMPORARY stand-in for the final-project management system, which does not exist yet.
 * It lets the acceptance tests compile and run. Tests passing against this stub confirm
 * only the wiring and the test infrastructure, not the correctness of the real system.
 * Run with -Dbridge=Real to use RealBridge instead.
 */
public class ProxyBridge implements ProjectSystemBridge {

    private static final String NOT_IMPLEMENTED = "not implemented yet";

    @Override
    public void registerStudent(String studentId, int yearOfStudy) {
        // not implemented yet
    }

    @Override
    public void registerAdvisor(String advisorName) {
        // not implemented yet
    }

    @Override
    public void approveProject(String projectCode) {
        // not implemented yet
    }

    @Override
    public SubmissionResult submitProposal(ProposalDetails details) {
        return SubmissionResult.rejected(List.of()); // not implemented yet
    }

    @Override
    public ProjectStatus getProjectStatus(String projectCode) {
        return null; // not implemented yet
    }

    @Override
    public RegistrationResult registerTeam(String projectCode, List<String> studentIds, String advisorName) {
        return RegistrationResult.failure(RegistrationFailureReason.OTHER, NOT_IMPLEMENTED);
    }

    @Override
    public List<String> getProjectTeam(String projectCode) {
        return List.of(); // not implemented yet
    }

    @Override
    public String getProjectAdvisor(String projectCode) {
        return null; // not implemented yet
    }
}
