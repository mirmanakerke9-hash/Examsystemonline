public class Main {
    public static void main(String[] args) {

        Question q1 = new Question("What is a class?", 3);
        Question q2 = new Question("What is Encapsulation?", 5);

        q1.displayInfo();
        q2.displayInfo();


        Candidate student1 = new Candidate("Satur", 7701);
        student1.showProfile();


        Exam midTerm = new Exam("A template", 90.0);
        Exam finalExam = new Exam("Data protection", 100.0);

        midTerm.compareDifficulty(finalExam);
    }
}