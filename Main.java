
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Card> cards = new ArrayList<>();
        cards.add(new Card("Card 1", false)); 
        cards.add(new Card("Card 2", true));  
        cards.add(new Card("Card 3", false)); 
        cards.add(new Card("Card 4", true));  

        System.out.println("Before:");
        print(cards);

        CardOrganizer organizer = new RecentMistakesFirstSorter();
        List<Card> organized = organizer.organize(cards);

        System.out.println("\nAfter mistakes:");
        print(organized);
    }

    private static void print(List<Card> cards) {
        for (Card c : cards) {
            System.out.println(c);
        }
    }
}
