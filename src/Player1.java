import java.util.ArrayList;
import java.util.List;

public class Player1 {
    private final String name;
    private final List<Card> hand = new ArrayList<>();

    public Player1(String name) {
        this.name = name;
    }

    public void takeCards(List<Card> cards) {
        hand.addAll(cards);
    }

    @Override
    public String toString() {
        return name + "'s hand: " + hand;
    }
}
