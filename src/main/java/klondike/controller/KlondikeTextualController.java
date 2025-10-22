package klondike.controller;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import klondike.model.hw02.Card;
import klondike.model.hw02.KlondikeModel;
import klondike.view.KlondikeTextualView;
import klondike.view.TextualView;

/**
 * A controller class for the Klondike Textual Game.
 */
public class KlondikeTextualController implements KlondikeController {
  private final Readable input;
  private final Appendable output;

  /**
   * constructor for klondiketextualcontroller.
   *
   * @param rd represents the readable.
   * @param ap represents the appendable.
   * @throws IllegalArgumentException if either is null.
   */
  public KlondikeTextualController(Readable rd, Appendable ap) throws IllegalArgumentException {
    if (rd == null || ap == null) {
      throw new IllegalArgumentException("Readable and Appendable cannot be null");
    }
    this.input = rd;
    this.output = ap;
  }

  @Override
  public <C extends Card> void playGame(KlondikeModel<C> model, List<C> deck, boolean shuffle,
                                        int numPiles, int numDraw)
      throws IllegalArgumentException, IllegalStateException {
    if (model == null) {
      throw new IllegalArgumentException("Model can't be null");
    }

    TextualView view = new KlondikeTextualView(model, this.output);
    startAndShow(model, view, deck, shuffle, numPiles, numDraw);

    Scanner scan = new Scanner(this.input);
    boolean running = true;

    while (running && !model.isGameOver()) {
      if (!scan.hasNext()) {
        throw new IllegalStateException("No more input.");
      }
      String cmd = scan.next();
      running = doDirection(cmd, scan, model, view);
    }

    if (running) {
      finishGame(model, view, deck.size());
    }
  }

  private <C extends Card> void startAndShow(KlondikeModel<C> m, TextualView v,
                                             List<C> deck, boolean shuffle,
                                             int piles, int draw) {
    try {
      m.startGame(deck, shuffle, piles, draw);
      v.render();
      appendHelper("\n");
      appendHelper("Score: " + m.getScore() + "\n");
    } catch (IOException e) {
      throw new IllegalStateException("Cannot output.", e);
    } catch (RuntimeException e) {
      throw new IllegalStateException("Game could not be started.", e);
    }
  }

  private <C extends Card> boolean doDirection(String cmd, Scanner scan,
                                               KlondikeModel<C> modell, TextualView vieww) {
    if ("q".equalsIgnoreCase(cmd)) {
      quitNow(vieww, modell);
      return false;
    }
    try {
      if ("dd".equals(cmd)) {
        modell.discardDraw();
        renderPlusScore(modell, vieww);
      } else if ("md".equals(cmd)) {
        int to = whichPosOrQuit(scan, modell, vieww);
        if (to == -1) {
          return false;
        }
        modell.moveDraw(to - 1);
        renderPlusScore(modell, vieww);
      } else if ("mdf".equals(cmd)) {
        int f = whichPosOrQuit(scan, modell, vieww);
        if (f == -1) {
          return false;
        }
        modell.moveDrawToFoundation(f - 1);
        renderPlusScore(modell, vieww);
      } else if ("mpf".equals(cmd)) {
        int from = whichPosOrQuit(scan, modell, vieww);
        if (from == -1) {
          return false;
        }
        int item = whichPosOrQuit(scan, modell, vieww);
        if (item == -1) {
          return false;
        }
        modell.moveToFoundation(from - 1, item - 1);
        renderPlusScore(modell, vieww);
      } else if ("mpp".equals(cmd)) {
        int from = whichPosOrQuit(scan, modell, vieww);
        if (from == -1) {
          return false;
        }
        int cnt = whichPosOrQuit(scan, modell, vieww);
        if (cnt == -1) {
          return false;
        }
        int to = whichPosOrQuit(scan, modell, vieww);
        if (to == -1) {
          return false;
        }
        modell.movePile(from - 1, cnt, to - 1);
        renderPlusScore(modell, vieww);
      } else {
        appendHelper("Invalid move. Play again. ");
        appendHelper("\n");
      }
    } catch (RuntimeException ex) {
      appendHelper("Invalid move. Play again. ");
      String msg = ex.getMessage();
      if (msg != null) {
        appendHelper(msg);
      }
      appendHelper("\n");
    }

    return true;
  }

  //figures out if next char is a positive number or a quit, and returns accordingly
  private <C extends Card> int whichPosOrQuit(Scanner scan, KlondikeModel<C> model,
                                              TextualView view) {
    while (scan.hasNext()) {
      if (scan.hasNextInt()) {
        int numb = scan.nextInt();
        if (numb >= 0) {
          return numb;
        }
      } else {
        String scanned = scan.next();
        if ("q".equalsIgnoreCase(scanned)) {
          quitNow(view, model);
          return -1;
        }
      }
    }
    throw new IllegalStateException("No more input.");
  }

  //helper to finish the game when needed
  private <C extends Card> void finishGame(KlondikeModel<C> model, TextualView view, int size) {
    if (model.getScore() == size) {
      appendHelper("You win!");
      appendHelper("\n");
    } else {
      appendHelper("Game over. Score: " + model.getScore() + "\n");
    }
  }

  //helper to quit the game when the "q" or "Q" is called in scan
  private <C extends Card> void quitNow(TextualView view, KlondikeModel<C> model) {
    appendHelper("Game quit!\n");
    appendHelper("State of game when quit:\n");
    try {
      view.render();
    } catch (IOException e) {
      throw new IllegalStateException(e);
    }
    appendHelper("\n");
    appendHelper("Score: " + model.getScore() + "\n");
  }

  //renders screen but also appends the score to the bottom of the view
  private <C extends Card> void renderPlusScore(KlondikeModel<C> model, TextualView view) {
    try {
      view.render();
    } catch (IOException e) {
      throw new IllegalStateException("Cannot output.", e);
    }
    appendHelper("\n");
    appendHelper("Score: ");
    appendHelper(String.valueOf(model.getScore()));
    appendHelper("\n");
  }

  //adds to the output
  private void appendHelper(String s) {
    try {
      this.output.append(s);
    } catch (IOException e) {
      throw new IllegalStateException("Cannot output.", e);
    }
  }
}
