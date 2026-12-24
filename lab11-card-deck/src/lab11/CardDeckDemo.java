package lab11;

import java.util.ArrayList;
import java.util.List;

/** Проверка колоды карт. */
public class CardDeckDemo {
    public static void main(String[] args) {
        Deck deck = new Deck();
        System.out.println("Создана колода из " + deck.size() + " карт.");

        deck.shuffle();
        System.out.println("Колода перетасована. Верхние 5 карт:");
        for (int i = 0; i < 5; i++) {
            System.out.println("  " + deck.getCards().get(deck.size() - 1 - i));
        }

        // Сдача карт в стороннюю структуру — руку игрока.
        List<Card> hand = new ArrayList<>(deck.deal(5));
        System.out.println("\nИгроку сдано " + hand.size() + " карт:");
        for (Card card : hand) {
            System.out.println("  " + card);
        }
        System.out.println("В колоде осталось " + deck.size() + " карт.");

        // Возврат одной карты в колоду.
        Card returned = hand.remove(0);
        try {
            deck.returnCard(returned);
            System.out.println("\nКарта «" + returned + "» возвращена в колоду. "
                    + "В колоде " + deck.size() + " карт.");
        } catch (DuplicateCardException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Повторный возврат той же карты — контроль дублирования.
        try {
            deck.returnCard(returned);
            System.out.println("ОШИБКА: дубликат не был обнаружен!");
        } catch (DuplicateCardException e) {
            System.out.println("Повторный возврат отклонён: " + e.getMessage());
        }

        // Попытка вернуть карту, которая и не выбывала из колоды.
        Card duplicate = new Card(Suit.SPADES, Rank.ACE);
        try {
            deck.returnCard(duplicate);
        } catch (DuplicateCardException e) {
            System.out.println("Возврат новой копии «" + duplicate + "» отклонён: "
                    + e.getMessage());
        }

        System.out.println("Итог: в руке " + hand.size() + " карт, в колоде "
                + deck.size() + " карт; всего " + (hand.size() + deck.size()) + " карт.");
    }
}
