package ac.college.projects.acceptance;

import ac.college.projects.bridge.ProjectStatus;
import ac.college.projects.bridge.ProposalDetails;
import ac.college.projects.bridge.ProposalField;
import ac.college.projects.bridge.SubmissionResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Story 1: a proposer adds a new project proposal. */
@DisplayName("Story 1 - submit a project proposal")
class ProposalStoryTest extends ProjectSystemTest {

    private static final String DANA_ID = "200000001";
    private static final int THIRD_YEAR = 3;

    @Test
    @DisplayName("A proposal with all details valid is accepted and is under review")
    void validProposalIsAcceptedAndUnderReview() {
        // given
        registerStudent(DANA_ID, THIRD_YEAR);

        // when
        SubmissionResult result = submitProposal(danasProposal().build());

        // then
        assertTrue(result.accepted(), "proposal should be accepted, but was: " + result);
        assertNotNull(result.projectCode(), "a project code should be issued");
        assertFalse(result.projectCode().isBlank(), "the project code should not be empty");
        assertEquals(ProjectStatus.UNDER_REVIEW, getProjectStatus(result.projectCode()));
    }

    @Test
    @DisplayName("A proposal without an email is not accepted and the email is reported missing")
    void proposalWithoutEmailIsNotAccepted() {
        // given
        registerStudent(DANA_ID, THIRD_YEAR);

        // when
        SubmissionResult result = submitProposal(danasProposal().email(null).build());

        // then
        assertFalse(result.accepted(), "proposal without email should not be accepted");
        assertNull(result.projectCode(), "no project code should be issued");
        assertTrue(result.missingFields().contains(ProposalField.EMAIL),
                "email should be reported as missing, but missing fields were: " + result.missingFields());
    }

    /** Dana Cohen's proposal with every field filled in correctly. */
    private static ProposalDetails.Builder danasProposal() {
        return ProposalDetails.builder()
                .projectName("Campus parking management system")
                .description("A system for managing parking permits and free spots on campus")
                .estimatedHours(400)
                .firstName("Dana")
                .lastName("Cohen")
                .email("dana@college.ac.il")
                .phone("050-1234567")
                .organization("The College");
    }
}
