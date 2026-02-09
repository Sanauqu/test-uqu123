public class Card {
    private String question;
    private boolean wrongLastRound;

    public Card(String question, boolean wrongLastRound) {
        this.question = question;
        this.wrongLastRound = wrongLastRound;
    }

    public boolean wasWrongInLastRound() {
        return wrongLastRound;
    }

    public String getQuestion() {
        return question;
    }

    @Override
    public String toString() {
        return question + (wrongLastRound ? " (WRONG)" : " (CORRECT)");
    }
}

