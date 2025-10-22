package klondike;

import static org.junit.Assert.assertEquals;

import java.util.List;
import klondike.model.hw02.BasicKlondike;
import klondike.view.KlondikeTextualView;
import org.junit.Test;

/**
 * A class to test the Klondike Textual View of the Klondike game.
 */
public class KlondikeTextualViewTests {

  @Test
  public void testConstructorView() {
    BasicKlondike game = new BasicKlondike();
    List deck = game.createNewDeck();
    game.startGame(deck, false, 3, 3);
    KlondikeTextualView view = new KlondikeTextualView(game);
    assertEquals(view.toString().isEmpty(), false);
  }

  @Test
  public void testInitialGame() {
    BasicKlondike game = new BasicKlondike();
    List deck = game.createNewDeck();
    game.startGame(deck, false, 3, 3);

    KlondikeTextualView view = new KlondikeTextualView(game);
    String output = view.toString();

    String expected = "Draw: 7♣, 8♣, 9♣\n"
        + "Foundation: <none>, <none>, <none>, <none>\n"
        + " A♣  ?  ?\n"
        + "    4♣  ?\n"
        + "       6♣";

    assertEquals(expected, view.toString());
  }

  @Test
  public void testFoundationWithAce() {
    BasicKlondike game = new BasicKlondike();
    List deck = game.createNewDeck();
    game.startGame(deck, false, 3, 3);

    game.moveToFoundation(0, 0);

    KlondikeTextualView view = new KlondikeTextualView(game);
    String output = view.toString();

    String expected = "Draw: 7♣, 8♣, 9♣\n"
        + "Foundation: A♣, <none>, <none>, <none>\n"
        + "  X  ?  ?\n"
        + "    4♣  ?\n"
        + "       6♣";

    assertEquals(expected, view.toString());
  }

  @Test
  public void testSevenPilesAndDiscardDrawChange() {
    BasicKlondike game = new BasicKlondike();
    List deck = game.createNewDeck();
    game.startGame(deck, false, 7, 3);

    game.discardDraw();

    KlondikeTextualView view = new KlondikeTextualView(game);
    String output = view.toString();

    String expected = "Draw: 6♢, 7♢, 8♢\n"
        + "Foundation: <none>, <none>, <none>, <none>\n"
        + " A♣  ?  ?  ?  ?  ?  ?\n"
        + "    8♣  ?  ?  ?  ?  ?\n"
        + "       A♠  ?  ?  ?  ?\n"
        + "          6♠  ?  ?  ?\n"
        + "            10♠  ?  ?\n"
        + "                K♠  ?\n"
        + "                   2♢";

    assertEquals(expected, view.toString());
  }
}