package ac.college.projects.bridge;

import java.util.List;

/** Skeleton for the future connection to the real final projects system. */
public class RealBridge implements ProjectSystemBridge {

    private static final String NOT_CONNECTED = "not connected to the real system yet";

    @Override
    public void registerStudent(String studentId, int yearOfStudy) {
        throw new UnsupportedOperationException(NOT_CONNECTED);
    }

    @Override
    public void registerAdvisor(String advisorName) {
        throw new UnsupportedOperationException(NOT_CONNECTED);
    }

    @Override
    public void approveProject(String projectCode) {
        throw new UnsupportedOperationException(NOT_CONNECTED);
    }

    @Override
    public SubmissionResult submitProposal(ProposalDetails details) {
        throw new UnsupportedOperationException(NOT_CONNECTED);
    }

    @Override
    public ProjectStatus getProjectStatus(String projectCode) {
        throw new UnsupportedOperationException(NOT_CONNECTED);
    }

    @Override
    public RegistrationResult registerTeam(String projectCode, List<String> studentIds, String advisorName) {
        throw new UnsupportedOperationException(NOT_CONNECTED);
    }

    @Override
    public List<String> getProjectTeam(String projectCode) {
        throw new UnsupportedOperationException(NOT_CONNECTED);
    }

    @Override
    public String getProjectAdvisor(String projectCode) {
        throw new UnsupportedOperationException(NOT_CONNECTED);
    }
}
