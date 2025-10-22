package klondike.model.hw02;

/**
 * An enum to represent which suit a specific card may be.
 */
public enum Suit {
  CLUBS("♣"),
  SPADES("♠"),
  DIAMONDS("♢"),
  HEARTS("♡");

  private final String suit;

  /**
   * Declares which suit a card is.
   *
   * @param suit of the card
   */
  Suit(String suit) {
    this.suit = suit;
  }

  /**
   * overrides the original toString to return actual suit symbol.
   *
   * @return suit symbol as a string.
   */
  public String toString() {
    return suit;
  }
}
