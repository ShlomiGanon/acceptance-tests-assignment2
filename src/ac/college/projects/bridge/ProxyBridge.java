package ac.college.projects.bridge;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * TEMPORARY stand-in for the final-project management system, which does not exist yet.
 * It lets the acceptance tests compile and run. Tests passing against this stub confirm
 * only the wiring and the test infrastructure, not the correctness of the real system.
 * Run with -Dbridge=Real to use RealBridge instead.
 */
public class ProxyBridge implements ProjectSystemBridge {

    private static final String NOT_IMPLEMENTED = "not implemented yet";

    private final Map<String, ProjectStatus> statusByProject = new HashMap<>();
    private int nextProjectNumber = 1;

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
        statusByProject.replace(projectCode, ProjectStatus.APPROVED);
    }

    @Override
    public SubmissionResult submitProposal(ProposalDetails details) {
        List<ProposalField> missing = new ArrayList<>();
        if (isBlank(details.projectName())) missing.add(ProposalField.PROJECT_NAME);
        if (isBlank(details.description())) missing.add(ProposalField.DESCRIPTION);
        if (details.estimatedHours() == null || details.estimatedHours() <= 0) missing.add(ProposalField.ESTIMATED_HOURS);
        if (isBlank(details.firstName())) missing.add(ProposalField.FIRST_NAME);
        if (isBlank(details.lastName())) missing.add(ProposalField.LAST_NAME);
        if (isBlank(details.email())) missing.add(ProposalField.EMAIL);
        if (isBlank(details.phone())) missing.add(ProposalField.PHONE);
        if (isBlank(details.organization())) missing.add(ProposalField.ORGANIZATION);
        if (!missing.isEmpty()) {
            return SubmissionResult.rejected(missing);
        }
        String code = "P-" + nextProjectNumber++;
        statusByProject.put(code, ProjectStatus.UNDER_REVIEW);
        return SubmissionResult.accepted(code);
    }

    @Override
    public ProjectStatus getProjectStatus(String projectCode) {
        return statusByProject.get(projectCode);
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

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
