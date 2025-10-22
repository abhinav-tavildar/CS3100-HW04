package klondike;

import java.io.InputStreamReader;
import klondike.controller.KlondikeController;
import klondike.controller.KlondikeTextualController;
import klondike.model.hw02.KlondikeModel;
import klondike.model.hw04.KlondikeCreator;

/**
 * Main class for all klondike related games.
 */
public final class Klondike {
  /**
   * the main method for Klondike.
   *
   * @param args which you input.
   */
  public static void main(String[] args) {
    if (args.length < 1) {
      throw new IllegalArgumentException("need to input which type of game");
    }

    String variant = args[0].toLowerCase();

    KlondikeCreator.GameType type;
    if (variant.equals("basic")) {
      type = KlondikeCreator.GameType.BASIC;
    } else if (variant.equals("whitehead")) {
      type = KlondikeCreator.GameType.WHITEHEAD;
    } else {
      throw new IllegalArgumentException("unknown variant: " + variant);
    }

    int cPiles = 7;
    int dPiles = 3;
    for (int index = 1; index < args.length && index <= 2; index++) {
      try {
        int num = Integer.parseInt(args[index]);
        if (num > 0) {
          if (index == 1) {
            cPiles = num;
          } else {
            dPiles = num;
          }
        }
      } catch (NumberFormatException e) {
        //don't do anything just ignore
      }
    }

    KlondikeModel model;
    if (type == KlondikeCreator.GameType.WHITEHEAD) {
      model = KlondikeCreator.create(KlondikeCreator.GameType.WHITEHEAD);
    } else {
      model = KlondikeCreator.create(KlondikeCreator.GameType.BASIC);
    }

    KlondikeController controller =
        new KlondikeTextualController(new InputStreamReader(System.in), System.out);
    controller.playGame(model, model.createNewDeck(), true, cPiles, dPiles);
  }
}
