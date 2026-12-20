package ac.college.projects.acceptance;

import ac.college.projects.bridge.ProposalDetails;
import ac.college.projects.bridge.RegistrationFailureReason;
import ac.college.projects.bridge.RegistrationResult;
import ac.college.projects.bridge.SubmissionResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Story 2: a student registers a team for a published project. */
@DisplayName("Story 2 - register a team for a project")
class RegistrationStoryTest extends ProjectSystemTest {

    private static final String DANA_ID = "200000001";
    private static final String YOSSI_ID = "200000002";
    private static final int THIRD_YEAR = 3;

    private int nextStudentId = 300000001;
    private int nextProjectNumber = 1;

    @Test
    @DisplayName("A valid team registers for an approved project and gets an access code")
    void validTeamRegistersForApprovedProject() {
        // given
        String project = submitAndApproveProject("Campus parking management system");
        registerStudent(DANA_ID, THIRD_YEAR);
        registerStudent(YOSSI_ID, THIRD_YEAR);
        advisorSupervisingProjects("Dr. Cohen", 2);

        // when
        RegistrationResult result = registerTeam(project, List.of(DANA_ID, YOSSI_ID), "Dr. Cohen");

        // then
        assertTrue(result.successful(), "registration should succeed, but was: " + result);
        assertNotNull(result.accessCode(), "an access code should be returned");
        assertFalse(result.accessCode().isBlank(), "the access code should not be empty");
        assertEquals(Set.of(DANA_ID, YOSSI_ID), new HashSet<>(getProjectTeam(project)),
                "the project team should be Dana and Yossi");
        assertEquals("Dr. Cohen", getProjectAdvisor(project));
    }

    @Test
    @DisplayName("Registration is rejected when the advisor already supervises 4 projects")
    void registrationRejectedWhenAdvisorReachedQuota() {
        // given
        String project = submitAndApproveProject("Campus parking management system");
        registerStudent(DANA_ID, THIRD_YEAR);
        registerStudent(YOSSI_ID, THIRD_YEAR);
        advisorSupervisingProjects("Dr. Levi", 4);

        // when
        RegistrationResult result = registerTeam(project, List.of(DANA_ID, YOSSI_ID), "Dr. Levi");

        // then
        assertFalse(result.successful(), "registration should fail, but was: " + result);
        assertNull(result.accessCode(), "no access code should be returned");
        assertEquals(RegistrationFailureReason.ADVISOR_QUOTA_EXCEEDED, result.failureReason());
        assertNotNull(result.message(), "a failure message should be returned");
        assertFalse(result.message().isBlank(), "the failure message should not be empty");
    }

    // --- setup helpers: every precondition is created through the bridge ---------------

    /** A proposal is submitted and then approved by the head of the projects unit. */
    private String submitAndApproveProject(String projectName) {
        SubmissionResult submission = submitProposal(ProposalDetails.builder()
                .projectName(projectName)
                .description("Final project: " + projectName)
                .estimatedHours(400)
                .firstName("Ruth")
                .lastName("Mizrahi")
                .email("ruth@college.ac.il")
                .phone("050-7654321")
                .organization("The College")
                .build());
        assertTrue(submission.accepted(), "precondition: proposal should be accepted, but was: " + submission);
        approveProject(submission.projectCode());
        return submission.projectCode();
    }

    /** Registers the advisor and gives them the given number of projects, each with its own pair of students. */
    private void advisorSupervisingProjects(String advisorName, int projectCount) {
        registerAdvisor(advisorName);
        for (int i = 0; i < projectCount; i++) {
            String project = submitAndApproveProject("Existing project " + nextProjectNumber++);
            List<String> pair = List.of(newThirdYearStudent(), newThirdYearStudent());
            RegistrationResult result = registerTeam(project, pair, advisorName);
            assertTrue(result.successful(),
                    "precondition: " + advisorName + " should get project " + (i + 1) + ", but was: " + result);
        }
    }

    private String newThirdYearStudent() {
        String id = String.valueOf(nextStudentId++);
        registerStudent(id, THIRD_YEAR);
        return id;
    }
}
