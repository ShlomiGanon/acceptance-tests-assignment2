package ac.college.projects.bridge;

/**
 * What a proposer enters when proposing a new project.
 * A field that was left empty is {@code null}.
 */
public final class ProposalDetails {

    private final String projectName;
    private final String description;
    private final Integer estimatedHours;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String phone;
    private final String organization;

    private ProposalDetails(Builder b) {
        this.projectName = b.projectName;
        this.description = b.description;
        this.estimatedHours = b.estimatedHours;
        this.firstName = b.firstName;
        this.lastName = b.lastName;
        this.email = b.email;
        this.phone = b.phone;
        this.organization = b.organization;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String projectName() { return projectName; }
    public String description() { return description; }
    public Integer estimatedHours() { return estimatedHours; }
    public String firstName() { return firstName; }
    public String lastName() { return lastName; }
    public String email() { return email; }
    public String phone() { return phone; }
    public String organization() { return organization; }

    @Override
    public String toString() {
        return "ProposalDetails[" + projectName + ", " + estimatedHours + "h, "
                + firstName + " " + lastName + ", " + email + ", " + phone + ", " + organization + "]";
    }

    /** Collects the proposal fields one by one; unset fields stay empty. */
    public static final class Builder {
        private String projectName;
        private String description;
        private Integer estimatedHours;
        private String firstName;
        private String lastName;
        private String email;
        private String phone;
        private String organization;

        private Builder() {
        }

        public Builder projectName(String value) { projectName = value; return this; }
        public Builder description(String value) { description = value; return this; }
        public Builder estimatedHours(Integer value) { estimatedHours = value; return this; }
        public Builder firstName(String value) { firstName = value; return this; }
        public Builder lastName(String value) { lastName = value; return this; }
        public Builder email(String value) { email = value; return this; }
        public Builder phone(String value) { phone = value; return this; }
        public Builder organization(String value) { organization = value; return this; }

        public ProposalDetails build() {
            return new ProposalDetails(this);
        }
    }
}
