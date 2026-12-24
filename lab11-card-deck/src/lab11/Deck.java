package lab11;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Колода из 52 карт: тасовка, сдача карт (карта выбывает из колоды)
 * и возврат карты в колоду с контролем дублирования.
 */
public class Deck {
    private final List<Card> cards = new ArrayList<>();

    public Deck() {
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new Card(suit, rank));
            }
        }
    }

    /** Перетасовать колоду. */
    public void shuffle() {
        Collections.shuffle(cards);
    }

    public int size() {
        return cards.size();
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    public boolean contains(Card card) {
        return cards.contains(card);
    }

    public List<Card> getCards() {
        return Collections.unmodifiableList(cards);
    }

    /**
     * Сдать одну карту: она удаляется из колоды и возвращается вызывающему коду
     * (его можно положить в руку игрока, на стол и т.п.).
     *
     * @throws IllegalStateException если колода пуста
     */
    public Card dealCard() {
        if (cards.isEmpty()) {
            throw new IllegalStateException("Колода пуста — сдавать больше нечего");
        }
        return cards.remove(cards.size() - 1);
    }

    /**
     * Сдать несколько карт в стороннюю структуру (список).
     *
     * @throws IllegalArgumentException если запрошено больше карт, чем есть в колоде
     */
    public List<Card> deal(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Количество карт не может быть отрицательным");
        }
        if (count > cards.size()) {
            throw new IllegalArgumentException(
                    "В колоде только " + cards.size() + " карт, запрошено " + count);
        }
        List<Card> dealt = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            dealt.add(dealCard());
        }
        return dealt;
    }

    /**
     * Вернуть карту в колоду. Контроль дублирования: если такая карта
     * (та же масть и достоинство) уже лежит в колоде — вернуть нельзя.
     *
     * @throws DuplicateCardException если карта уже есть в колоде
     */
    public void returnCard(Card card) throws DuplicateCardException {
        if (card == null) {
            throw new IllegalArgumentException("Карта не задана");
        }
        if (cards.contains(card)) {
            throw new DuplicateCardException(
                    "Карта «" + card + "» уже есть в колоде — дублирование запрещено");
        }
        cards.add(card);
    }
}
