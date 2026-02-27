import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Enemy {
    private int summa_card = 0;
    List<Card> hand_card = new ArrayList<>();
    Card first_card = new Card();

    public void set_first_card() {
        first_card = hand_card.getFirst();
    }

    public void add_new_card(Card card) {
        hand_card.add(card);
    }

    public void print_hand_card() {
        for (Card card : hand_card) {
            card.print_card();
        }
    }

    public int summa_full_card() {
        summa_card = 0;
        for (Card card : hand_card) {
            summa_card += card.get_number_card();
        }
        return summa_card;
    }

    public boolean take_card() {
        Random random = new Random();
        int rand_num = random.nextInt(9);

        int result = summa_card + rand_num;

        return result <= 21;
    }
}
