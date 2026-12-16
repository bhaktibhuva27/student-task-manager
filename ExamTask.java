
public class ExamTask extends Task {

    private String subject;
    private String examType;

    public ExamTask(String title, String deadline, String subject, String examType) {
        super(title, deadline);
        this.subject = subject;
        this.examType = examType;
    }

    public String getSubject() {
        return subject;
    }

    public String getExamType() {
        return examType;
    }

    @Override
    public void displayDetails() {
        System.out.println("Subject: " + subject);
        System.out.println("Exam Type: " + examType);
    }
}

