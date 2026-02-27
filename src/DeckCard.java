import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DeckCard {
    private int size_deck_card = 32;
    List<Card> deck_card = new ArrayList<>();

    public DeckCard () {
        for (int j = 0; j < 4; j++) {
            for (int i = 0; i < 8; i++) {
                Card card = new Card();
                card.setNumber(i + 1);
                card.setSuit(j);
                deck_card.add(card);
            }
        }
    }

    public void print_deck_card() {
        for (Card card : deck_card) {
            card.print_card();
        }
    }

    public void shuffling_card() {
        Random random = new Random();

        for (int i = 0; i < size_deck_card; i++) {
            int rand = random.nextInt(size_deck_card);

            Card card_temp = new Card();

            card_temp = deck_card.get(rand).getCard();

            deck_card.remove(rand);

            rand = random.nextInt(size_deck_card);

            deck_card.add(rand, card_temp);
        }
    }
}
