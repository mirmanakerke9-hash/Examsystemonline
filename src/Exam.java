public class Exam {
    private String subject;
    private double passingScore;

    public Exam(String subject, double passingScore) {
        this.subject = subject;
        this.passingScore = passingScore;
    }

    public String getSubject() {
        return subject;
    }
    public double getPassingScore() {
        return passingScore;
    }

    public void compareDifficulty(Exam otherExam) {
        System.out.println("Comparing " + this.subject + " with " + otherExam.getSubject() + ":");
        if (this.passingScore > otherExam.passingScore) {
            System.out.println("-> " + this.subject + " has a higher passing score.");
        } else if (this.passingScore < otherExam.passingScore) {
            System.out.println("-> " + otherExam.getSubject() + " has a higher passing score.");
        } else {
            System.out.println("-> Both exams have the same passing score.");
        }
    }
}
