package klondike.model.hw04;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import klondike.model.hw02.Card;
import klondike.model.hw02.KlondikeCardImp;
import klondike.model.hw02.KlondikeModel;
import klondike.model.hw02.Pile;
import klondike.model.hw02.Suit;

/**
 * Abstract class for any types of klondike games.
 */
public abstract class AbstractKlondike implements KlondikeModel {
  protected List<Pile> cascadePiles;
  protected List<Pile> foundationPiles;
  protected List<Card> yetToDraw;
  protected Pile drawDeck;
  protected boolean gameStarted;
  protected int numDraw;
  protected int totalNumCards;

  /**
   * Constructor for abstract klondike.
   */
  public AbstractKlondike() {
    cascadePiles = new ArrayList<>();
    foundationPiles = new ArrayList<>();
    drawDeck = new Pile();
    yetToDraw = new ArrayList<>();
    gameStarted = false;
    numDraw = 0;
    totalNumCards = 0;
  }

  @Override
  public List<Card> createNewDeck() {
    List<Card> cardDeck = new ArrayList<>();
    for (Suit suit : Suit.values()) {
      for (int cardNum = 1; cardNum <= 13; cardNum++) {
        cardDeck.add(new KlondikeCardImp(cardNum, suit));
      }
    }
    return cardDeck;
  }

  @Override
  public void startGame(List deck, boolean shuffle, int numPiles, int numDraw) {
    validateStartGame(deck, numPiles, numDraw);

    List<Card> workable = new ArrayList<>(deck);
    totalNumCards = workable.size();
    if (shuffle) {
      Collections.shuffle(workable);
    }

    int deckIndex = 0;
    for (int currPile = 0; currPile < numPiles; currPile++) {
      cascadePiles.add(new Pile());
    }

    for (int row = 0; row < numPiles; row++) {
      for (int pile = row; pile < numPiles; pile++) {
        cascadePiles.get(pile).add(workable.get(deckIndex));
        deckIndex++;
      }
    }

    for (int idx = 0; idx < numDraw && deckIndex < workable.size(); idx++) {
      this.drawDeck.add(workable.get(deckIndex));
      deckIndex++;
    }
    for (int di = deckIndex; di < workable.size(); di++) {
      this.yetToDraw.add(workable.get(di));
    }
    this.numDraw = numDraw;

    for (Suit suit : Suit.values()) {
      int aceCount = 0;
      for (Card card : workable) {
        KlondikeCardImp specCard = (KlondikeCardImp) card;
        if (specCard.getSuit() == suit && specCard.getNum() == 1) {
          aceCount++;
        }
      }
      for (int indx = 0; indx < aceCount; indx++) {
        foundationPiles.add(new Pile());
      }
    }

    this.gameStarted = true;
  }

  /**
   * throws any exceptions if needed.
   *
   * @param deck the deck that will be used.
   * @param numPiles is the number of cascade piles.
   * @param numDraw is the number of draw piles.
   */
  protected void validateStartGame(List deck, int numPiles, int numDraw) {
    if (gameStarted) {
      throw new IllegalStateException("Game already started");
    }
    if (deck == null) {
      throw new IllegalArgumentException("Deck is null");
    }
    if (numPiles < 1 || numDraw < 1) {
      throw new IllegalArgumentException("Number of piles or draw must be greater than 1");
    }
    if (!deckNotValidCheck(deck)) {
      throw new IllegalArgumentException("Deck is not valid");
    }
    if (deck.size() < (numPiles * (numPiles + 1)) / 2) {
      throw new IllegalArgumentException("Deck too small");
    }
  }

  @Override
  public void moveToFoundation(int srcPile, int foundationPile) {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    if (srcPile < 0 || srcPile >= cascadePiles.size()) {
      throw new IllegalArgumentException("Invalid source pile index");
    }
    if (foundationPile < 0 || foundationPile >= foundationPiles.size()) {
      throw new IllegalArgumentException("Invalid foundation pile index");
    }

    Pile sourcePile = cascadePiles.get(srcPile);
    if (sourcePile.isEmpty()) {
      throw new IllegalStateException("Source pile is empty");
    }

    KlondikeCardImp movingCard = (KlondikeCardImp) sourcePile.top();
    Pile targetFoundation = foundationPiles.get(foundationPile);
    KlondikeCardImp topOfFoundation = null;
    if (!targetFoundation.isEmpty()) {
      topOfFoundation = (KlondikeCardImp) targetFoundation.top();
    }
    if (!movingCard.canMoveToFoundation(topOfFoundation)) {
      throw new IllegalStateException("Invalid move to foundation pile");
    }
    sourcePile.removeTop();
    targetFoundation.add(movingCard);
  }

  @Override
  public void moveDrawToFoundation(int foundationPile) {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    if (foundationPile < 0 || foundationPile >= foundationPiles.size()) {
      throw new IllegalArgumentException("Invalid foundation pile index");
    }
    if (drawDeck.isEmpty()) {
      throw new IllegalStateException("Draw deck is empty");
    }

    KlondikeCardImp movingCard = (KlondikeCardImp) drawDeck.get(0);
    Pile targetFoundation = foundationPiles.get(foundationPile);

    KlondikeCardImp topOfFoundation = null;
    if (!targetFoundation.isEmpty()) {
      topOfFoundation = (KlondikeCardImp) targetFoundation.top();
    }

    if (!movingCard.canMoveToFoundation(topOfFoundation)) {
      throw new IllegalStateException("Invalid move to foundation pile");
    }

    drawDeck.removeFirst();
    targetFoundation.add(movingCard);
  }

  @Override
  public int getNumRows() {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    int maxHeight = 0;
    for (Pile pile : cascadePiles) {
      if (pile.size() > maxHeight) {
        maxHeight = pile.size();
      }
    }
    return maxHeight;
  }

  @Override
  public int getNumPiles() {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    return cascadePiles.size();
  }

  @Override
  public int getNumDraw() {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    return numDraw;
  }

  @Override
  public int getScore() {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    int score = 0;
    for (Pile pile : foundationPiles) {
      score += pile.size();
    }
    return score;
  }

  @Override
  public int getPileHeight(int pileNum) {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    if (pileNum < 0 || pileNum >= cascadePiles.size()) {
      throw new IllegalArgumentException("Invalid pile index");
    }
    return cascadePiles.get(pileNum).size();
  }

  @Override
  public Card getCardAt(int foundationPile) {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    if (foundationPile < 0 || foundationPile >= foundationPiles.size()) {
      throw new IllegalArgumentException("Invalid foundation pile index");
    }
    Pile pile = foundationPiles.get(foundationPile);
    if (pile.isEmpty()) {
      return null;
    }
    return pile.top();
  }

  @Override
  public List<Card> getDrawCards() {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    List<Card> visible = new ArrayList<>();
    List<Card> cards = drawDeck.getCards();
    for (int idx = 0; idx < numDraw && idx < cards.size(); idx++) {
      visible.add(cards.get(idx));
    }
    return visible;
  }

  @Override
  public int getNumFoundations() {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    return foundationPiles.size();
  }

  /**
   * returns true if deck is valid and false if not.
   *
   * @param deck is the deck that is being checked.
   * @return whether or not deck is valid.
   */
  protected boolean deckNotValidCheck(List<KlondikeCardImp> deck) {
    if (deck == null || deck.isEmpty()) {
      return false;
    }

    List<List<KlondikeCardImp>> allRuns = separateDeckBySuit(deck);
    if (allRuns == null) {
      return false;
    }

    int expectedLength = getExpectedRunLength(allRuns);
    if (expectedLength == -1) {
      return false;
    }

    return validateAllRuns(allRuns, expectedLength);
  }

  /**
   * helper to separate deck by suit.
   *
   * @param deck that is being separated.
   * @return the list of each run by suit.
   */
  protected List<List<KlondikeCardImp>> separateDeckBySuit(List<KlondikeCardImp> deck) {
    List<KlondikeCardImp> hearts = new ArrayList<>();
    List<KlondikeCardImp> diamonds = new ArrayList<>();
    List<KlondikeCardImp> clubs = new ArrayList<>();
    List<KlondikeCardImp> spades = new ArrayList<>();

    for (KlondikeCardImp card : deck) {
      if (card == null) {
        return null;
      }
      if (card.getSuit() == Suit.HEARTS) {
        hearts.add(card);
      } else if (card.getSuit() == Suit.DIAMONDS) {
        diamonds.add(card);
      } else if (card.getSuit() == Suit.CLUBS) {
        clubs.add(card);
      } else if (card.getSuit() == Suit.SPADES) {
        spades.add(card);
      } else {
        return null;
      }
    }

    List<List<KlondikeCardImp>> allRuns = new ArrayList<>();
    allRuns.add(hearts);
    allRuns.add(diamonds);
    allRuns.add(clubs);
    allRuns.add(spades);
    return allRuns;
  }

  /**
   * helper to find run length of one length which will check against other runs.
   *
   * @param allRuns is a list of all the runs.
   * @return the length of the expected runs .
   */
  protected int getExpectedRunLength(List<List<KlondikeCardImp>> allRuns) {
    int expectedLength = -1;
    for (List<KlondikeCardImp> run : allRuns) {
      if (!run.isEmpty()) {
        int uniqueCount = countUniqueRanks(run);
        if (expectedLength == -1) {
          expectedLength = uniqueCount;
        } else if (uniqueCount != expectedLength) {
          return -1;
        }
      }
    }
    return expectedLength;
  }

  /**
   * helper to count the number of unique ranks.
   *
   * @param run is the run that is given.
   * @return the number of unique ranks in int form.
   */
  protected int countUniqueRanks(List<KlondikeCardImp> run) {
    int uniqueCount = 0;
    for (int rank = 1; rank <= 13; rank++) {
      boolean found = false;
      for (KlondikeCardImp card : run) {
        if (card.getNum() == rank) {
          found = true;
        }
      }
      if (found) {
        uniqueCount++;
      }
    }
    return uniqueCount;
  }

  /**
   * validates all runs and returns true if they are all valid (combines all other helpers).
   *
   * @param allRuns is all the runs in this deck
   * @param expectedLength is the expected length of each deck
   * @return whether all runs are valid or not
   */
  protected boolean validateAllRuns(List<List<KlondikeCardImp>> allRuns, int expectedLength) {
    for (List<KlondikeCardImp> run : allRuns) {
      if (!run.isEmpty()) {
        if (!hasAce(run)) {
          return false;
        }
        if (!hasConsecutiveRanks(run, expectedLength)) {
          return false;
        }
      }
    }
    return true;
  }

  /**
   * returns true if this run has an ace.
   *
   * @param run is the run that is given.
   * @return true if this run has an ace, false ortherwise
   */
  protected boolean hasAce(List<KlondikeCardImp> run) {
    for (KlondikeCardImp card : run) {
      if (card.getNum() == 1) {
        return true;
      }
    }
    return false;
  }

  /**
   * returns true if this run has consecutive ranks.
   *
   * @param run the run that is being given.
   * @param expectedLength is the expected length of the run.
   * @return whether or not this run has consecutive rnaks.
   */
  protected boolean hasConsecutiveRanks(List<KlondikeCardImp> run, int expectedLength) {
    for (int rank = 1; rank <= expectedLength; rank++) {
      boolean found = false;
      for (KlondikeCardImp card : run) {
        if (card.getNum() == rank) {
          found = true;
        }
      }
      if (!found) {
        return false;
      }
    }
    return true;
  }
}