package ac.college.projects.acceptance;

import ac.college.projects.bridge.ProjectStatus;
import ac.college.projects.bridge.ProjectSystemBridge;
import ac.college.projects.bridge.ProposalDetails;
import ac.college.projects.bridge.ProxyBridge;
import ac.college.projects.bridge.RealBridge;
import ac.college.projects.bridge.RegistrationResult;
import ac.college.projects.bridge.SubmissionResult;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;

/**
 * Base class of the acceptance tests. The tests use only the operations below,
 * which forward to a {@link ProjectSystemBridge}. The bridge is chosen with the
 * system property {@code bridge}: "Proxy" (default) or "Real".
 */
public abstract class ProjectSystemTest {

    private ProjectSystemBridge bridge;

    public void setBridge(ProjectSystemBridge bridge) {
        this.bridge = bridge;
    }

    /** Every test gets a new bridge, so tests share no state. */
    @BeforeEach
    void selectBridge() {
        String kind = System.getProperty("bridge", "Proxy");
        switch (kind) {
            case "Proxy":
                setBridge(new ProxyBridge());
                break;
            case "Real":
                setBridge(new RealBridge());
                break;
            default:
                throw new IllegalArgumentException("Unknown bridge '" + kind + "', use -Dbridge=Proxy or -Dbridge=Real");
        }
    }

    protected void registerStudent(String studentId, int yearOfStudy) {
        bridge.registerStudent(studentId, yearOfStudy);
    }

    protected void registerAdvisor(String advisorName) {
        bridge.registerAdvisor(advisorName);
    }

    protected void approveProject(String projectCode) {
        bridge.approveProject(projectCode);
    }

    protected SubmissionResult submitProposal(ProposalDetails details) {
        return bridge.submitProposal(details);
    }

    protected ProjectStatus getProjectStatus(String projectCode) {
        return bridge.getProjectStatus(projectCode);
    }

    protected RegistrationResult registerTeam(String projectCode, List<String> studentIds, String advisorName) {
        return bridge.registerTeam(projectCode, studentIds, advisorName);
    }

    protected List<String> getProjectTeam(String projectCode) {
        return bridge.getProjectTeam(projectCode);
    }

    protected String getProjectAdvisor(String projectCode) {
        return bridge.getProjectAdvisor(projectCode);
    }
}
