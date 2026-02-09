import java.util.ArrayList;
import java.util.List;

public class RecentMistakesFirstSorter implements CardOrganizer {

    @Override
    public List<Card> organize(List<Card> cards) {
        List<Card> mistakes = new ArrayList<>();
        List<Card> correct = new ArrayList<>();

        // stable partition
        for (Card c : cards) {
            if (c.wasWrongInLastRound()) {
                mistakes.add(c);
            } else {
                correct.add(c);
            }
        }

        List<Card> result = new ArrayList<>();
        result.addAll(mistakes);
        result.addAll(correct);
        return result;
    }
}

