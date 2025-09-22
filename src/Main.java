//broadly visible class
public class Main {

    //java default stuff - main doesn't return anything but it is calleable
    public static void main(String[] args) {

        //Object new instance of Deck
        Deck deck = new Deck();

        //method call on the deck object to randomize cards
        deck.shuffle();

        //Object new instance of Player1 and 2
        Player1 Inigo = new Player1("Inigo Montoya");
        Player2 Princess   = new Player2("Princess");

        // method call of deal on the deck, returning some number of cards
        Inigo.takeCards(deck.deal(5));
        Princess.takeCards(deck.deal(5));

        //prints to the console string plus the size of the remaining deck
        System.out.println(Inigo);
        System.out.println(Princess);

        System.out.println("\nCards left in deck: " + deck.size());

//        //draws 2 new cards (but not applied to specific player)
//        System.out.println("\nDrawing 2 new cards:");
//        for (Card c : deck.deal(2)) {
//            System.out.println(c);
//        }
//
//        System.out.println("\nCards left in deck: " + deck.size());

        //each player takes 2 cards, but it doesn't replace cards in the hand. Future ver look at how to replace.
        Inigo.takeCards(deck.deal(2));
        Princess.takeCards(deck.deal(2));

        System.out.println("\nAfter drawing 2 more each:");
        System.out.println(Inigo);
        System.out.println(Princess);
        System.out.println("\nCards left in deck: " + deck.size());
    }
}
