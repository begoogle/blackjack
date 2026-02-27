public class Card {
    private int number_card;
    private String suit_card;
    private final String[] suit = {"Hearts", "Spades", "Diamond", "Clubs"};

    public Card getCard() {
        return this;
    }

    public int get_number_card() {
        return number_card;
    }

    public void setNumber(int number) {
        number_card = number;
    }

    public void setSuit(int index) {
        this.suit_card = suit[index];
    }

    public void print_card() {
        System.out.println("Number -> " + number_card + "\tSuit -> " + suit_card);
    }
}
