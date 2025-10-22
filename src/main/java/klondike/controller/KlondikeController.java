package klondike.controller;

import java.util.List;
import klondike.model.hw02.Card;
import klondike.model.hw02.KlondikeModel;

/**
 * Interface for the controller of a KlondikeController.
 */
public interface KlondikeController {

  /**
   * Plays a game of solitaire using the model that is given.
   *
   * @param model that is given.
   * @param deck that is given.
   * @param shuffle in boolean form.
   * @param numPiles represents the number of cascade piles.
   * @param numDraw represents the number of draw cards.
   * @param <C> represents the type of cards.
   * @throws IllegalArgumentException if model is null
   * @throws IllegalStateException if game already started
   */
  <C extends Card> void playGame(KlondikeModel<C> model, List<C> deck, boolean shuffle,
                                 int numPiles, int numDraw) throws IllegalArgumentException,
      IllegalStateException;
}
