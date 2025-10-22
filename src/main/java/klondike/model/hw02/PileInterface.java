package klondike.model.hw02;

import java.util.List;

/**
 * An interface to represent a pile of cards.
 * Basically a list but with some fancier, klondike specific methods.
 */
public interface PileInterface {

  /**
   * adds a card to the pile.
   *
   * @param cardd is the card added to the pile.
   */
  void add(Card cardd);

  /**
   * removes the top card of the pile.
   *
   * @return the card removed from the pile.
   */
  Card removeTop();

  /**
   * gets the top card of the pile.
   *
   * @return the top card of the pile
   */
  Card top();

  /**
   * size of the pile of cards.
   *
   * @return the size of the card pile.
   */
  int size();

  /**
   * gets the card of an index in this pile.
   *
   * @param index of the card that will be retrieved.
   * @return the card of that index
   */
  Card get(int index);

  /**
   * figures whether the pile is empty.
   *
   * @return true if the pile is empty, false if the pile is not empty.
   */
  boolean isEmpty();

  /**
   * reveals whether the card looked for is visible or no.
   *
   * @param index of the card being looked for.
   * @return whether the card is visible or no.
   */
  boolean isVisible(int index);

  /**
   * returns a list of cards.
   *
   * @return list of cards
   */
  List<Card> getCards();

  /**
   * Adds a list/pile of cards to another pile.
   *
   * @param cards which will be added
   */
  void addAll(List<Card> cards);

  /**
   * Removes the first card from the draw deck.
   *
   * @return the card that has been removed.
   */
  Card removeFirst();
}
