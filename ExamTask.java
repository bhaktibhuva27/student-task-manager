public class ExamTask extends Task {
    private String subject;
    private String examType;

    public ExamTask(String title, String deadline, String subject, String examType) {
        super(title, deadline);
        setSubject(subject);
        setExamType(examType);
    }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = validField(subject, "Subject"); }

    public String getExamType() { return examType; }
    public void setExamType(String examType) { this.examType = validField(examType, "Exam type"); }

    private String validField(String value, String name) {
        if (value == null || value.isBlank() || value.contains("|"))
            throw new IllegalArgumentException(name + " is invalid.");
        return value.trim();
    }

    @Override public void displayDetails() {
        System.out.println("Subject: " + subject);
        System.out.println("Exam Type: " + examType);
    }

    @Override public String toFileRecord() {
        return "EXAM|" + getTitle() + "|" + getDeadline() + "|" +
                isCompleted() + "|" + subject + "|" + examType;
    }

    @Override public boolean matchesSubject(String keyword) {
        return subject.toLowerCase().contains(keyword.toLowerCase());
    }
}
