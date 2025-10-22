package klondike.model.hw02;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * An implementation of the Klondike Game Model.
 */
public class BasicKlondike implements KlondikeModel {
  private List<Pile> cascadePiles;
  private List<Pile> foundationPiles;
  private List<Card> yetToDraw;
  private Pile drawDeck;
  private boolean gameStarted;
  private int numDraw;
  private int totalNumCards;

  /**
   *Constructor to initialize all values of a BasicKlondike.
   */
  public BasicKlondike() {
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
  public void startGame(List deck, boolean shuffle, int numPiles, int numDraw)
      throws IllegalArgumentException, IllegalStateException {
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
    for (int i = 0; i < numDraw && deckIndex < workable.size(); i++) {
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
        KlondikeCardImp k = (KlondikeCardImp) card;
        if (k.getSuit() == suit && k.getNum() == 1) {
          aceCount++;
        }
      }
      for (int i = 0; i < aceCount; i++) {
        foundationPiles.add(new Pile());
      }
    }
    this.gameStarted = true;
  }

  //helper to catch exceptions for start game to shorten starGame
  private void validateStartGame(List deck, int numPiles, int numDraw) {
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

  //helper to see if the deck is valid or not
  private boolean deckNotValidCheck(List<KlondikeCardImp> deck) {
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

  //helper to separate decks by suit
  private List<List<KlondikeCardImp>> separateDeckBySuit(List<KlondikeCardImp> deck) {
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

  //helper to see the expected rank for the runs
  private int getExpectedRunLength(List<List<KlondikeCardImp>> allRuns) {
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

  //helper to count how many unique ranks there
  private int countUniqueRanks(List<KlondikeCardImp> run) {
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

  //helper to see if all runs are actually valid
  private boolean validateAllRuns(List<List<KlondikeCardImp>> allRuns, int expectedLength) {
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

  //helper to check if the list of cards has an ace
  private boolean hasAce(List<KlondikeCardImp> run) {
    for (KlondikeCardImp card : run) {
      if (card.getNum() == 1) {
        return true;
      }
    }
    return false;
  }

  //helper to check if the list of cards has consecutive ranks(numbers)
  private boolean hasConsecutiveRanks(List<KlondikeCardImp> run, int expectedLength) {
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

  @Override
  public void movePile(int srcPile, int numCards, int destPile)
      throws IllegalArgumentException, IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    if (srcPile < 0 || srcPile >= cascadePiles.size()
        || destPile < 0 || destPile >= cascadePiles.size()) {
      throw new IllegalArgumentException("Invalid pile index");
    }
    if (srcPile == destPile) {
      throw new IllegalArgumentException("Source and destination piles cannot be the same");
    }
    if (numCards < 1) {
      throw new IllegalArgumentException("Must move at least one card");
    }

    Pile sourcePile = cascadePiles.get(srcPile);
    Pile targetPile = cascadePiles.get(destPile);

    if (sourcePile.isEmpty()) {
      throw new IllegalStateException("Source pile is empty");
    }
    if (numCards > sourcePile.size()) {
      throw new IllegalArgumentException("Not enough cards to move");
    }

    List<Card> movingCards = new ArrayList<>(
        sourcePile.getCards().subList(sourcePile.size() - numCards, sourcePile.size()));
    KlondikeCardImp firstMoving = (KlondikeCardImp) movingCards.get(0);

    if (targetPile.isEmpty()) {
      if (firstMoving.getNum() != 13) {
        throw new IllegalStateException("Can only place a King on an empty pile");
      }
    } else {
      KlondikeCardImp destTop = (KlondikeCardImp) targetPile.top();
      if (!firstMoving.allowedToMoveOnto(destTop)) {
        throw new IllegalStateException("Invalid move onto cascade pile");
      }
    }

    for (int idx = 0; idx < numCards; idx++) {
      sourcePile.removeTop();
    }
    targetPile.addAll(movingCards);
  }

  @Override
  public void moveDraw(int destPile) throws IllegalArgumentException, IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    if (destPile < 0 || destPile >= cascadePiles.size()) {
      throw new IllegalArgumentException("Invalid pile index");
    }
    if (drawDeck.isEmpty()) {
      throw new IllegalStateException("Draw deck is empty");
    }

    Pile targetPile = cascadePiles.get(destPile);
    KlondikeCardImp movingCard = (KlondikeCardImp) drawDeck.get(0);
    if (targetPile.isEmpty()) {
      if (movingCard.getNum() != 13) {
        throw new IllegalStateException("Can only place a King on an empty Cascade Pile");
      }
    } else {
      KlondikeCardImp destTop = (KlondikeCardImp) targetPile.top();
      if (!movingCard.allowedToMoveOnto(destTop)) {
        throw new IllegalStateException("Invalid move onto cascade pile");
      }
    }

    drawDeck.removeFirst();
    targetPile.add(movingCard);
  }


  @Override
  public void moveToFoundation(int srcPile, int foundationPile)
      throws IllegalArgumentException, IllegalStateException {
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
  public void moveDrawToFoundation(int foundationPile)
      throws IllegalArgumentException, IllegalStateException {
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
  public void discardDraw() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    if (drawDeck.isEmpty()) {
      throw new IllegalStateException("No draw cards to discard");
    }

    //discards visible cards only
    int toDiscard = numDraw;
    if (drawDeck.size() < numDraw) {
      toDiscard = drawDeck.size();
    }

    for (int i = 0; i < toDiscard; i++) {
      yetToDraw.add(drawDeck.removeFirst());
    }

    int refillAmt = -1; //i put -1 as a placeholder
    if (yetToDraw.size() < numDraw) {
      refillAmt = yetToDraw.size();
    } else {
      refillAmt = numDraw;
    }

    for (int i = 0; i < refillAmt; i++) {
      drawDeck.add(yetToDraw.remove(0));
    }
  }

  @Override
  public int getNumRows() throws IllegalStateException {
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
  public int getNumPiles() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    return cascadePiles.size();
  }

  @Override
  public int getNumDraw() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    return numDraw;
  }

  @Override
  public boolean isGameOver() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }

    if (getScore() == totalNumCards) {
      return true;
    }

    if (drawDeck.isEmpty() && yetToDraw.isEmpty()) {
      return true;
    }

    return false;
  }


  @Override
  public int getScore() throws IllegalStateException {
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
  public int getPileHeight(int pileNum) throws IllegalArgumentException, IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    if (pileNum < 0 || pileNum >= cascadePiles.size()) {
      throw new IllegalArgumentException("Invalid pile index");
    }
    return cascadePiles.get(pileNum).size();
  }

  @Override
  public Card getCardAt(int pileNum, int card)
      throws IllegalArgumentException, IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    if (pileNum < 0 || pileNum >= cascadePiles.size()) {
      throw new IllegalArgumentException("Invalid pile index");
    }
    Pile pile = cascadePiles.get(pileNum);
    if (card < 0 || card >= pile.size()) {
      throw new IllegalArgumentException("Invalid card index");
    }
    if (!isCardVisible(pileNum, card)) {
      throw new IllegalArgumentException("Card at this position is not visible");
    }
    return pile.get(card);
  }

  @Override
  public Card getCardAt(int foundationPile)
      throws IllegalArgumentException, IllegalStateException {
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
  public boolean isCardVisible(int pileNum, int card)
      throws IllegalArgumentException, IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    if (pileNum < 0 || pileNum >= cascadePiles.size()) {
      throw new IllegalArgumentException("Invalid pile index");
    }
    return cascadePiles.get(pileNum).isVisible(card);
  }

  @Override
  public List<Card> getDrawCards() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    List<Card> visible = new ArrayList<>();
    List<Card> cards = drawDeck.getCards();
    for (int i = 0; i < numDraw && i < cards.size(); i++) {
      visible.add(cards.get(i));
    }

    return visible;
  }


  @Override
  public int getNumFoundations() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    return foundationPiles.size();
  }
}
