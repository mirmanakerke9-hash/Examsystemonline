public class Question {
    private String text;
    private int difficultyLevel;

    public Question(String text, int difficultyLevel) {
        this.text = text;
        this.difficultyLevel = difficultyLevel;
    }
    public String getText() {
        return text;
    }
    public void setText(String text) {
        this.text = text;
    }
    public int getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(int difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    public void displayInfo() {
        System.out.println("Question: " + text + " [Difficulty: " + difficultyLevel + "]");
    }
}