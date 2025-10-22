package klondike.model.hw02;

import java.util.ArrayList;
import java.util.List;

/**
 * A class to represent a pile of cards.
 * Basically a list but with some fancier, klondike specific methods.
 */
public class Pile implements PileInterface {
  private final List<Card> cards;

  /**
   * Constructor that creates an empty ArrayList.
   */
  public Pile() {
    this.cards = new ArrayList<>();
  }

  /**
   * Constructor that creates a custom pile.
   *
   * @param startingCards creates a pile based on the startingCards.
   */
  public Pile(List<Card> startingCards) {
    this.cards = new ArrayList<>(startingCards);
  }

  @Override
  public void add(Card cardd) {
    cards.add(cardd);
  }

  @Override
  public Card removeTop() {
    return cards.remove(cards.size() - 1);
  }

  @Override
  public Card top() {
    return cards.get(cards.size() - 1);
  }

  @Override
  public int size() {
    return cards.size();
  }

  @Override
  public Card get(int index) {
    return cards.get(index);
  }

  @Override
  public boolean isEmpty() {
    return cards.isEmpty();
  }

  @Override
  public boolean isVisible(int index) {
    if (index < 0 || index >= cards.size()) {
      throw new IllegalArgumentException("Invalid card index");
    }
    return index == cards.size() - 1;
  }

  @Override
  public List<Card> getCards() {
    return new ArrayList<>(cards);
  }

  @Override
  public void addAll(List<Card> cards) {
    for (Card card : cards) {
      this.add(card);
    }
  }

  @Override
  public Card removeFirst() {
    return cards.remove(0);
  }
}
