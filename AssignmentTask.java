public class AssignmentTask extends Task {
    private String subject;
    private String submissionType;

    public AssignmentTask(String title, String deadline, String subject, String submissionType) {
        super(title, deadline);
        setSubject(subject);
        setSubmissionType(submissionType);
    }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = validField(subject, "Subject"); }

    public String getSubmissionType() { return submissionType; }
    public void setSubmissionType(String submissionType) {
        this.submissionType = validField(submissionType, "Submission type");
    }

    private String validField(String value, String name) {
        if (value == null || value.isBlank() || value.contains("|"))
            throw new IllegalArgumentException(name + " is invalid.");
        return value.trim();
    }

    @Override public void displayDetails() {
        System.out.println("Subject: " + subject);
        System.out.println("Submission Type: " + submissionType);
    }

    @Override public String toFileRecord() {
        return "ASSIGNMENT|" + getTitle() + "|" + getDeadline() + "|" +
                isCompleted() + "|" + subject + "|" + submissionType;
    }

    @Override public boolean matchesSubject(String keyword) {
        return subject.toLowerCase().contains(keyword.toLowerCase());
    }
}
