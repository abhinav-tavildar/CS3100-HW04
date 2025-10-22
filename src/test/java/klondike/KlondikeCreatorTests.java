package klondike;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.List;
import klondike.model.hw02.Card;
import klondike.model.hw02.KlondikeModel;
import klondike.model.hw04.KlondikeCreator;
import klondike.model.hw04.KlondikeCreator.GameType;
import org.junit.Test;

/**
 * Tests for the Klondike creator factory.
 */
public class KlondikeCreatorTests {

  @Test
  public void testCreateBasicModelShowsTop() {
    KlondikeModel model = KlondikeCreator.create(GameType.BASIC);
    List<Card> deck = model.createNewDeck();
    model.startGame(deck, false, 7, 3);

    assertFalse(model.isCardVisible(6, 0));
    assertTrue(model.isCardVisible(6, 6));
  }

  @Test
  public void testCreateWhiteheadShowsAllCards() {
    KlondikeModel model = KlondikeCreator.create(GameType.WHITEHEAD);
    List<Card> deck = model.createNewDeck();
    model.startGame(deck, false, 7, 3);

    assertTrue(model.isCardVisible(6, 0));
    assertTrue(model.isCardVisible(6, 6));
  }

  @Test
  public void testBasicPileNums() {
    KlondikeModel model = KlondikeCreator.create(GameType.BASIC);
    List<Card> deck = model.createNewDeck();
    model.startGame(deck, false, 7, 3);

    assertEquals(7, model.getNumPiles());
    assertEquals(3, model.getNumDraw());
  }

  @Test
  public void testCreateWhiteheadPileNums() {
    KlondikeModel model = KlondikeCreator.create(GameType.WHITEHEAD);
    List<Card> deck = model.createNewDeck();
    model.startGame(deck, false, 7, 3);

    assertEquals(7, model.getNumPiles());
    assertEquals(3, model.getNumDraw());
  }
}