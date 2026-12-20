package ac.college.projects.bridge;

import java.util.List;

/** The answer the proposer gets after confirming a proposal. */
public final class SubmissionResult {

    private final boolean accepted;
    private final String projectCode;
    private final List<ProposalField> missingFields;

    private SubmissionResult(boolean accepted, String projectCode, List<ProposalField> missingFields) {
        this.accepted = accepted;
        this.projectCode = projectCode;
        this.missingFields = List.copyOf(missingFields);
    }

    public static SubmissionResult accepted(String projectCode) {
        return new SubmissionResult(true, projectCode, List.of());
    }

    public static SubmissionResult rejected(List<ProposalField> missingFields) {
        return new SubmissionResult(false, null, missingFields);
    }

    public boolean accepted() { return accepted; }

    /** The issued project code, or {@code null} when the proposal was not accepted. */
    public String projectCode() { return projectCode; }

    /** The required fields that were missing or invalid; empty when accepted. */
    public List<ProposalField> missingFields() { return missingFields; }

    @Override
    public String toString() {
        return accepted ? "accepted, code " + projectCode : "rejected, missing " + missingFields;
    }
}
