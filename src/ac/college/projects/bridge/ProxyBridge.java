package ac.college.projects.bridge;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * TEMPORARY stand-in for the final-project management system, which does not exist yet.
 * It lets the acceptance tests compile and run. Tests passing against this stub confirm
 * only the wiring and the test infrastructure, not the correctness of the real system.
 * It keeps only the minimal bookkeeping the four acceptance scenarios need.
 * Run with -Dbridge=Real to use RealBridge instead.
 */
public class ProxyBridge implements ProjectSystemBridge {

    private static final int MAX_PROJECTS_PER_ADVISOR = 4;

    private final Map<String, ProjectStatus> statusByProject = new HashMap<>();
    private final Map<String, List<String>> teamByProject = new HashMap<>();
    private final Map<String, String> advisorByProject = new HashMap<>();
    private int nextProjectNumber = 1;

    @Override
    public void registerStudent(String studentId, int yearOfStudy) {
        // nothing to record for the current scenarios
    }

    @Override
    public void registerAdvisor(String advisorName) {
        // nothing to record for the current scenarios
    }

    @Override
    public void approveProject(String projectCode) {
        statusByProject.replace(projectCode, ProjectStatus.APPROVED);
    }

    @Override
    public SubmissionResult submitProposal(ProposalDetails details) {
        if (details.email() == null || details.email().isBlank()) {
            return SubmissionResult.rejected(List.of(ProposalField.EMAIL));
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
        long supervised = advisorByProject.values().stream().filter(advisorName::equals).count();
        if (supervised >= MAX_PROJECTS_PER_ADVISOR) {
            return RegistrationResult.failure(RegistrationFailureReason.ADVISOR_QUOTA_EXCEEDED,
                    advisorName + " already supervises " + MAX_PROJECTS_PER_ADVISOR + " projects");
        }
        teamByProject.put(projectCode, List.copyOf(studentIds));
        advisorByProject.put(projectCode, advisorName);
        return RegistrationResult.success("ACCESS-" + projectCode);
    }

    @Override
    public List<String> getProjectTeam(String projectCode) {
        return teamByProject.getOrDefault(projectCode, List.of());
    }

    @Override
    public String getProjectAdvisor(String projectCode) {
        return advisorByProject.get(projectCode);
    }
}
