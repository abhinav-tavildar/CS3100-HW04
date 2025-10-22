package klondike.model.hw02;

/**
 * An implementation of Klondike Card which represents a card in the Klondike game.
 */
public class KlondikeCardImp implements KlondikeCard {
  private final int cardNum;
  private final Suit suit;

  /**
   * A constructor which initializes card number and suit.
   *
   * @param cardNum represents the number on the card.
   * @param suit represents the suit of the card.
   */
  public KlondikeCardImp(int cardNum, Suit suit) {
    if (cardNum < 1 || cardNum > 13) {
      throw new IllegalArgumentException("Invalid card number");
    }
    this.cardNum = cardNum;
    this.suit = suit;
  }

  @Override
  public int getNum() {
    return cardNum;
  }

  @Override
  public Suit getSuit() {
    return suit;
  }

  @Override
  public boolean isRed() {
    return this.suit == Suit.HEARTS || this.suit == Suit.DIAMONDS;
  }

  @Override
  public boolean sameColor(KlondikeCardImp other) {

    return this.isRed() == other.isRed();
  }

  /**
   * returns card value and suit in the format numbersuit.
   * also converts 1, 11, 12, 13 to A, J, Q, K respectively if required.
   *
   * @return string version of card.
   */
  public String toString() {
    String numtoStr = "";
    if (cardNum == 1) {
      numtoStr = "A";
    } else if (cardNum == 11) {
      numtoStr = "J";
    } else if (cardNum == 12) {
      numtoStr = "Q";
    } else if (cardNum == 13) {
      numtoStr = "K";
    } else {
      numtoStr = cardNum + "";
    }
    return numtoStr + suit;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof Card other)) {
      return false;
    }
    return this.toString().equals(other.toString());
  }

  @Override
  public int hashCode() {
    return toString().hashCode();
  }

  @Override
  public boolean allowedToMoveOnto(KlondikeCardImp target) {
    if (target == null) {
      return false;
    }
    return !this.sameColor(target) && this.getNum() + 1 == target.getNum();
  }

  @Override
  public boolean canMoveToFoundation(KlondikeCardImp topOfFoundation) {
    if (topOfFoundation == null) {
      return this.cardNum == 1;
    }
    return this.suit == topOfFoundation.suit && this.cardNum == topOfFoundation.cardNum + 1;
  }
}
