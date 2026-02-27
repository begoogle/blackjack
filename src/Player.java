import java.util.ArrayList;
import java.util.List;

public class Player {
    List<Card> hand_card = new ArrayList<>();

    public void add_new_card(Card card) {
        hand_card.add(card);
    }

    public void print_hand_card() {
        for (Card card : hand_card) {
            card.print_card();
        }
    }

    public int summa_full_card() {
        int summa = 0;
        for (Card card : hand_card) {
            summa += card.get_number_card();
        }
        return summa;
    }
}
