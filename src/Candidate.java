public class Candidate {
    private String fullName;
    private int candidateId;

    public Candidate(String fullName, int candidateId) {
        this.fullName = fullName;
        this.candidateId = candidateId;
    }

    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public int getCandidateId() {
        return candidateId;
    }
    public void setCandidateId(int candidateId) {
        this.candidateId = candidateId;
    }

    public void showProfile() {
        System.out.println("Candidate: " + fullName + " (ID: " + candidateId + ")");
    }
}
