public class LogicGame {
    DeckCard deckCard = new DeckCard();
    Player player = new Player();
    Enemy enemy = new Enemy();

    public void completion(DeckCard deck_card) {
        this.deckCard = deck_card;
    }
    private final int maximum = 21;

    public boolean check_sum(int number) {
        return number < maximum;
    }

    public boolean check_players(Player player, Enemy enemy) {
        return player.summa_full_card() > enemy.summa_full_card();
    }

    public void distribution(Player player, Enemy enemy) {
        for (int i = 0; i < 2; i++) {
            player.add_new_card(deckCard.deck_card.getFirst());
            deckCard.deck_card.remove(deckCard.deck_card.getFirst());
            enemy.add_new_card(deckCard.deck_card.getFirst());
            deckCard.deck_card.remove(deckCard.deck_card.getFirst());
        }
    }

    public void finish (Player player, Enemy enemy) {
        System.out.println("Результаты: ");
        System.out.println("Вы -> " + player.summa_full_card());
        System.out.println("Враг -> " + enemy.summa_full_card());
        System.out.print("Итог -> ");
        if (check_sum(player.summa_full_card())) {
            if (check_sum(enemy.summa_full_card())) {
                if (check_players(player, enemy)) {
                    System.out.println("Вы выигрвыаете!");
                }
                else {
                    System.out.println("Вы проигрываете!");
                }
            }
            else {
                System.out.println("Вы выигрываете! У врага перебор");
            }
        }
        else {
            System.out.println("Вы проигрываете! У вас перебор");
        }
    }
}
