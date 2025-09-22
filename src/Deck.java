//import java utils
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;


public class Deck {

    //scopes it so code only inside the Deck class can access the list
    private final List<Card> cards = new ArrayList<>();

    //constructor using for loops to go through suits and ranks
    public Deck() {
        for (Suit s : Suit.values()) {
            for (Rank r : Rank.values()) {
                cards.add(new Card(s, r));
            }
        }
    }

    //shuffle method using the built in shuffle for java
    public void shuffle() {
        Collections.shuffle(cards);
    }

    //spits out the remaining number of cards from the deck after deal
    public int size() {
        return cards.size();
    }

    //deal
    public List<Card> deal(int n) {

        //validation of deck size, else throw an exception
        if (n > cards.size()) throw new NoSuchElementException("Insufficient cards in deck");

        //stored dealt cards
        List<Card> hand = new ArrayList<>(n);


        for (int i = 0; i < n; i++) {

            //-1 for card 'size' is about indexing and the last card in the deck(after shuffle above).
            hand.add(cards.remove(cards.size() - 1));
        }

        //new list of cards
        return hand;
    }
}

