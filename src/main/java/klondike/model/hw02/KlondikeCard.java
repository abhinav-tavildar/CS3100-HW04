package klondike.model.hw02;

/**
 * An interface to represent a Klondike Card with added methods.
 */
public interface KlondikeCard extends Card {

  /**
   * method to retrieve the card number.
   *
   * @return the card number as an integer.
   */
  public int getNum();

  /**
   * method to retrieve the card suit.
   *
   * @return the card suit as a Suit enum.
   */
  public Suit getSuit();

  /**
   * method to learn if card is red or not.
   *
   * @return true if card is red.
   */
  boolean isRed();

  /**
   * method to learn if two cards are the same color.
   *
   * @param other represents the other card.
   * @return true if both cards are the same color.
   */
  boolean sameColor(KlondikeCardImp other);

  /**
   * States whether or not you may move this card on top of another card.
   * Meant for cascade pile movement.
   *
   * @param target which is the card you are targetting to put this one over.
   * @return whether or not you may move this card on top of another card.
   */
  boolean allowedToMoveOnto(KlondikeCardImp target);

  /**
   * States whether or not you may move this card on top of another card.
   *
   * @param target which is the card you are targetting to put this one over.
   * @return whether or not you may move this card on top of another card.
   */
  boolean canMoveToFoundation(KlondikeCardImp target);
}
