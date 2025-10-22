package klondike.model.hw04;

import klondike.model.hw02.BasicKlondike;
import klondike.model.hw02.KlondikeModel;

/**
 * Factory which has create method, allowing to choose gametype.
 */
public final class KlondikeCreator {

  /**
   * represents the two different types of games (so far), basic and whitehead klondike.
   */
  public enum GameType { BASIC, WHITEHEAD }

  private KlondikeCreator() {}

  /**
   * Creates the game based on the game type input.
   *
   * @param gameType enum which represents which game type.
   * @return the klondike model.
   */
  public static KlondikeModel create(GameType gameType) {
    switch (gameType) {
      case BASIC: return new BasicKlondike();
      case WHITEHEAD: return new WhiteheadKlondike();
      default: throw new IllegalArgumentException("Unknown type: " + gameType);
    }
  }
}
