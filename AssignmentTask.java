
public class AssignmentTask extends Task {

    private String subject;
    private String submissionType;

    public AssignmentTask(String title, String deadline, String subject, String submissionType) {
        super(title, deadline);
        this.subject = subject;
        this.submissionType = submissionType;
    }

    public String getSubject() {
        return subject;
    }

    public String getSubmissionType() {
        return submissionType;
    }

    @Override
    public void displayDetails() {
        System.out.println("Subject: " + subject);
        System.out.println("Submission Type: " + submissionType);
    }
}

