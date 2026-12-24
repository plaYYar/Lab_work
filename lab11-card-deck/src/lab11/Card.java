package lab11;

import java.util.Objects;

/**
 * Игровая карта. Равенство определяется мастью и достоинством:
 * две «дамы пик» — это одна и та же карта (дубликат).
 */
public class Card implements Comparable<Card> {
    private final Suit suit;
    private final Rank rank;

    public Card(Suit suit, Rank rank) {
        if (suit == null || rank == null) {
            throw new IllegalArgumentException("Масть и достоинство должны быть заданы");
        }
        this.suit = suit;
        this.rank = rank;
    }

    public Suit getSuit() {
        return suit;
    }

    public Rank getRank() {
        return rank;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Card)) {
            return false;
        }
        Card card = (Card) other;
        return suit == card.suit && rank == card.rank;
    }

    @Override
    public int hashCode() {
        return Objects.hash(suit, rank);
    }

    @Override
    public int compareTo(Card other) {
        int bySuit = suit.ordinal() - other.suit.ordinal();
        return bySuit != 0 ? bySuit : rank.ordinal() - other.rank.ordinal();
    }

    @Override
    public String toString() {
        String rankName = rank.ordinal() <= Rank.TEN.ordinal() ? rank.getTitle() : rank.getTitle();
        return rankName + " " + suit.getSymbol() + " (" + suit.getTitle() + ")";
    }
}
