import java.util.Scanner;

public class Main {
    public static void main() {
        Scanner in = new Scanner(System.in);
        DeckCard deckCard = new DeckCard();
        Player player = new Player();
        Enemy enemy = new Enemy();
        LogicGame logicGame = new LogicGame();

        deckCard.shuffling_card();

        logicGame.completion(deckCard);

        logicGame.distribution(player, enemy);
        enemy.set_first_card();

        while (true) {
            System.out.println("Первая карта дилера:");
            enemy.first_card.print_card();
            int size = enemy.hand_card.size();
            System.out.println("У дилера еще карт: " + (size - 1));
            System.out.println("Ваши карты:");
            player.print_hand_card();
            System.out.println("Сумма вашей руки: " + player.summa_full_card());

            System.out.print("\nВзять карту?\nДа - 0\tНет - 1 -> ");
            int yn = in.nextInt();
            if (yn <= 0) {
                player.add_new_card(deckCard.deck_card.getFirst());
                deckCard.deck_card.remove(deckCard.deck_card.getFirst());
                logicGame.completion(deckCard);
                if (enemy.take_card()) {
                    System.out.println("Враг берет карту");
                    enemy.add_new_card(deckCard.deck_card.getFirst());
                    deckCard.deck_card.remove(deckCard.deck_card.getFirst());
                    logicGame.completion(deckCard);
                }
            }
            else {
                if (enemy.take_card()) {
                    System.out.println("Враг берет карту");
                    enemy.add_new_card(deckCard.deck_card.getFirst());
                    deckCard.deck_card.remove(deckCard.deck_card.getFirst());
                    logicGame.completion(deckCard);
                }
                logicGame.finish(player, enemy);
                break;
            }
        }
    }
}
