package ac.college.projects.bridge;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * TEMPORARY stand-in for the final-project management system, which does not exist yet.
 * It lets the acceptance tests compile and run. Tests passing against this stub confirm
 * only the wiring and the test infrastructure, not the correctness of the real system.
 * Run with -Dbridge=Real to use RealBridge instead.
 */
public class ProxyBridge implements ProjectSystemBridge {

    private static final int THIRD_YEAR = 3;
    private static final int MAX_STUDENTS_PER_PROJECT = 2;
    private static final int MAX_PROJECTS_PER_ADVISOR = 4;

    private final Map<String, ProjectStatus> statusByProject = new HashMap<>();
    private final Map<String, List<String>> teamByProject = new HashMap<>();
    private final Map<String, String> advisorByProject = new HashMap<>();
    private final Map<String, Integer> yearByStudent = new HashMap<>();
    private final Set<String> studentsInProjects = new HashSet<>();
    private final Set<String> advisors = new HashSet<>();
    private int nextProjectNumber = 1;

    @Override
    public void registerStudent(String studentId, int yearOfStudy) {
        yearByStudent.put(studentId, yearOfStudy);
    }

    @Override
    public void registerAdvisor(String advisorName) {
        advisors.add(advisorName);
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
        if (!statusByProject.containsKey(projectCode)) {
            return fail(RegistrationFailureReason.PROJECT_NOT_FOUND, "No project with code " + projectCode);
        }
        if (statusByProject.get(projectCode) != ProjectStatus.APPROVED) {
            return fail(RegistrationFailureReason.PROJECT_NOT_APPROVED, "Project " + projectCode + " is not open for registration");
        }
        if (studentIds.isEmpty() || studentIds.size() > MAX_STUDENTS_PER_PROJECT) {
            return fail(RegistrationFailureReason.TOO_MANY_STUDENTS, "A team has 1 to " + MAX_STUDENTS_PER_PROJECT + " students");
        }
        for (String id : studentIds) {
            if (!Integer.valueOf(THIRD_YEAR).equals(yearByStudent.get(id))) {
                return fail(RegistrationFailureReason.STUDENT_NOT_ELIGIBLE, "Student " + id + " is not a third-year student");
            }
            if (studentsInProjects.contains(id)) {
                return fail(RegistrationFailureReason.STUDENT_ALREADY_IN_PROJECT, "Student " + id + " already has a project");
            }
        }
        if (!advisors.contains(advisorName)) {
            return fail(RegistrationFailureReason.ADVISOR_NOT_FOUND, "Unknown advisor " + advisorName);
        }
        if (advisorByProject.values().stream().filter(advisorName::equals).count() >= MAX_PROJECTS_PER_ADVISOR) {
            return fail(RegistrationFailureReason.ADVISOR_QUOTA_EXCEEDED,
                    advisorName + " already supervises " + MAX_PROJECTS_PER_ADVISOR + " projects");
        }
        teamByProject.put(projectCode, List.copyOf(studentIds));
        advisorByProject.put(projectCode, advisorName);
        studentsInProjects.addAll(studentIds);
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

    private static RegistrationResult fail(RegistrationFailureReason reason, String message) {
        return RegistrationResult.failure(reason, message);
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
