package klondike;

import static org.junit.Assert.assertEquals;

import java.util.List;
import klondike.model.hw02.BasicKlondike;
import klondike.model.hw02.Card;
import klondike.model.hw02.KlondikeModel;
import org.junit.Test;

/**
 * A class for testing the KlondikeModel. All tests
 * in this class cannot create Card type objects. Instead,
 * the tests use the createNewDeck method to help create
 * example games.
 */
public class KlondikeModelTests {
  private BasicKlondike testingModel;
  private List<Card> deck;


  /**
   * Sorry, I ran out of time to write tests for most valid method functionalities.
   * I mainly have exception checking.
   */

  @Test(expected = IllegalStateException.class)
  public void testConstructorButGameNotStarted() {
    BasicKlondike model = new BasicKlondike();
    model.getNumPiles();
  }

  @Test
  public void testConstructorWithGameStart() {
    BasicKlondike model = new BasicKlondike();
    List<Card> deck = model.createNewDeck();
    model.startGame(deck, false, 7, 3);
    assertEquals(7, model.getNumPiles());
    assertEquals(3, model.getNumDraw());
  }

  @Test
  public void testStartGameValidSetup() {
    BasicKlondike testingModel = new BasicKlondike();
    List<Card> deck = testingModel.createNewDeck();
    testingModel.startGame(deck, false, 7, 3);
    assertEquals(7, testingModel.getNumPiles());
    assertEquals(3, testingModel.getNumDraw());
  }

  @Test
  public void testCreateNewDeckValid() {
    BasicKlondike testingModel = new BasicKlondike();
    List<Card> deck1 = testingModel.createNewDeck();
    List<Card> deck2 = testingModel.createNewDeck();

    assertEquals(52, deck1.size());
    assertEquals(deck1, deck2);
  }

  @Test
  public void testStartGameValid() {
    BasicKlondike testingModel = new BasicKlondike();
    List<Card> deck = testingModel.createNewDeck();
    testingModel.startGame(deck, false, 7, 3);

    assertEquals(7, testingModel.getNumPiles());
    assertEquals(3, testingModel.getNumDraw());
    assertEquals(testingModel.getNumFoundations() == 4, true);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testStartGameDiffRunLengths() {
    BasicKlondike testingModel = new BasicKlondike();
    List<Card> deck = testingModel.createNewDeck();
    deck.remove(5);
    testingModel.startGame(deck, false, 7, 3);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testStartGameMissingAnAceForaRun() {
    BasicKlondike testingModel = new BasicKlondike();
    List<Card> deck = testingModel.createNewDeck();
    deck.remove(0);
    testingModel.startGame(deck, false, 7, 3);
  }

  @Test(expected = IllegalStateException.class)
  public void testStartGameTwice() {
    BasicKlondike testingModel = new BasicKlondike();
    List<Card> deck = testingModel.createNewDeck();
    testingModel.startGame(deck, false, 7, 3);
    testingModel.startGame(deck, false, 7, 3);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testStartGameDeckIsNull() {
    BasicKlondike testingModel = new BasicKlondike();
    testingModel.startGame(null, false, 7, 3);
  }

  @Test(expected = IllegalStateException.class)
  public void testMovePileBeforeStarting() {
    BasicKlondike modelForTest = new BasicKlondike();
    modelForTest.movePile(0, 1, 1);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMovePileButSourceIsDestination() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 2, 1);
    modelForTest.movePile(0, 1, 0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMovePileInvalidIndex() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 3, 1);
    modelForTest.movePile(-1, 1, 99);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMovePileMoreThanSourceContains() {
    KlondikeModel<Card> modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 3, 1);
    modelForTest.movePile(0, 2, 1);
  }

  @Test(expected = IllegalStateException.class)
  public void testMoveDrawBeforeStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    modelForTest.moveDraw(0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMoveDrawInvalidDestination() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    modelForTest.moveDraw(-1);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMoveDrawDestinationTooHigh() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    modelForTest.moveDraw(modelForTest.getNumPiles());
  }

  @Test(expected = IllegalStateException.class)
  public void testMoveToFoundationBeforeStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    modelForTest.moveToFoundation(0, 0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMoveToFoundationInvalidSource() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    modelForTest.moveToFoundation(-1, 0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMoveToFoundationInvalidFoundationIndex() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    modelForTest.moveToFoundation(0, modelForTest.getNumFoundations());
  }

  @Test(expected = IllegalStateException.class)
  public void testMoveDrawToFoundationBeforeStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    modelForTest.moveDrawToFoundation(0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMoveDrawToFoundationInvalidIndex() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    modelForTest.moveDrawToFoundation(-1);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testMoveDrawToFoundationIndexTooHigh() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    modelForTest.moveDrawToFoundation(modelForTest.getNumFoundations());
  }

  @Test(expected = IllegalStateException.class)
  public void testDiscardDrawBeforeStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    modelForTest.discardDraw();
  }

  @Test(expected = IllegalStateException.class)
  public void testGetNumPilesBeforeStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    modelForTest.getNumPiles();
  }

  @Test
  public void testGetNumPilesAfterStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    assertEquals(7, modelForTest.getNumPiles());
  }

  @Test(expected = IllegalStateException.class)
  public void testGetPileHeightBeforeStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    modelForTest.getPileHeight(0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testGetPileHeightInvalidIndex() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    modelForTest.getPileHeight(-1);
  }

  @Test
  public void testGetPileHeightValidPiles() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);

    assertEquals(1, modelForTest.getPileHeight(0));
    assertEquals(7, modelForTest.getPileHeight(6));
  }

  @Test(expected = IllegalStateException.class)
  public void testGetCardAtBeforeStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    modelForTest.getCardAt(0, 0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testGetCardAtInvalidPileIndex() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    modelForTest.getCardAt(100, 0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testGetCardAtInvalidCardIndex() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    modelForTest.getCardAt(0, 5);
  }

  @Test
  public void testGetCardAtValidTopCard() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    assertEquals(deck.get(0), modelForTest.getCardAt(0, 0));
  }

  @Test(expected = IllegalStateException.class)
  public void testGetNumFoundationsBeforeStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    modelForTest.getNumFoundations();
  }

  @Test
  public void testGetNumFoundationsAfterStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    assertEquals(4, modelForTest.getNumFoundations());
  }

  @Test(expected = IllegalStateException.class)
  public void testGetScoreBeforeStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    modelForTest.getScore();
  }

  @Test
  public void testGetScoreInitialZero() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    assertEquals(0, modelForTest.getScore());
  }

  @Test
  public void testGetScoreIncreasesAfterAceToFoundation() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);

    assertEquals(0, modelForTest.getScore());
    modelForTest.moveToFoundation(0, 0);
    assertEquals(1, modelForTest.getScore());
  }

  @Test(expected = IllegalStateException.class)
  public void testIsGameOverBeforeStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    modelForTest.isGameOver();
  }

  @Test
  public void testIsGameOverFalseAfterStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    assertEquals(false, modelForTest.isGameOver());
  }

  @Test(expected = IllegalStateException.class)
  public void testGetNumDrawBeforeStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    modelForTest.getNumDraw();
  }

  @Test
  public void testGetNumDrawAfterStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    assertEquals(3, modelForTest.getNumDraw());
  }

  @Test(expected = IllegalStateException.class)
  public void testGetDrawCardsBeforeStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    modelForTest.getDrawCards();
  }

  @Test
  public void testGetDrawCardsInitialSize() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);

    assertEquals(modelForTest.getNumDraw(), modelForTest.getDrawCards().size());
  }

  @Test
  public void testDiscardDrawChangesDrawSequence() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);

    List<Card> before = modelForTest.getDrawCards();
    modelForTest.discardDraw();
    List<Card> after = modelForTest.getDrawCards();
    assertEquals(before.size(), after.size());

    boolean different = false;
    for (int i = 0; i < before.size(); i++) {
      if (!before.get(i).equals(after.get(i))) {
        different = true;
      }
    }
    assertEquals(true, different);
  }

  @Test(expected = IllegalStateException.class)
  public void testIsCardVisibleBeforeStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    modelForTest.isCardVisible(0, 0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testIsCardVisibleInvalidIndicesThrow() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    modelForTest.isCardVisible(-1, 0);
  }

  @Test
  public void testIsCardVisibleTopOfEachPileTrue() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);

    boolean allTopsVisible = true;
    for (int p = 0; p < modelForTest.getNumPiles(); p++) {
      int h = modelForTest.getPileHeight(p);
      if (h > 0) {
        if (!modelForTest.isCardVisible(p, h - 1)) {
          allTopsVisible = false;
        }
      }
    }
    assertEquals(true, allTopsVisible);
  }

  @Test(expected = IllegalStateException.class)
  public void testGetNumRowsBeforeStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    modelForTest.getNumRows();
  }

  @Test
  public void testGetNumRowsAfterStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    assertEquals(7, modelForTest.getNumRows());
  }

  @Test(expected = IllegalStateException.class)
  public void testGetCardAtFoundationBeforeStart() {
    BasicKlondike modelForTest = new BasicKlondike();
    modelForTest.getCardAt(0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testGetCardAtFoundationInvalidIndex() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    modelForTest.getCardAt(modelForTest.getNumFoundations());
  }

  @Test
  public void testGetCardAtFoundationAfterAceMoved() {
    BasicKlondike modelForTest = new BasicKlondike();
    List<Card> deck = modelForTest.createNewDeck();
    modelForTest.startGame(deck, false, 7, 3);
    modelForTest.moveToFoundation(0, 0);
    assertEquals(deck.get(0), modelForTest.getCardAt(0));
  }
}
