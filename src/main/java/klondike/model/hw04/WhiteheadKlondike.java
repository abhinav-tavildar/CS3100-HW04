package klondike.model.hw04;

import java.util.ArrayList;
import java.util.List;
import klondike.model.hw02.Card;
import klondike.model.hw02.KlondikeCardImp;
import klondike.model.hw02.Pile;
import klondike.model.hw02.Suit;

/**
 * A class to represent the whitehead klondike game.
 */
public class WhiteheadKlondike extends AbstractKlondike {

  @Override
  public void movePile(int srcPile, int numCards, int destPile) {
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

    if (sourcePile.isEmpty()) {
      throw new IllegalStateException("Source pile is empty");
    }
    if (numCards > sourcePile.size()) {
      throw new IllegalArgumentException("Not enough cards to move");
    }

    List<Card> movingCards = new ArrayList<>(
        sourcePile.getCards().subList(sourcePile.size() - numCards, sourcePile.size()));

    if (movingCards.size() > 1) {
      List<KlondikeCardImp> run = new ArrayList<>();
      for (Card card : movingCards) {
        run.add((KlondikeCardImp) card);
      }
      if (!isValidRun(run)) {
        throw new IllegalStateException("Run must be same suit and descending by 1");
      }
    }

    KlondikeCardImp firstMoving = (KlondikeCardImp) movingCards.get(0);
    Pile targetPile = cascadePiles.get(destPile);

    if (!targetPile.isEmpty()) {
      KlondikeCardImp destTop = (KlondikeCardImp) targetPile.top();
      if (!isValidMove(destTop, firstMoving)) {
        throw new IllegalStateException("Invalid move onto cascade pile");
      }
    }

    for (int idx = 0; idx < numCards; idx++) {
      sourcePile.removeTop();
    }
    targetPile.addAll(movingCards);
  }

  @Override
  public void moveDraw(int destPile) {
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

    if (!targetPile.isEmpty()) {
      KlondikeCardImp destTop = (KlondikeCardImp) targetPile.top();
      if (!isValidMove(destTop, movingCard)) {
        throw new IllegalStateException("Invalid move onto cascade pile");
      }
    }

    drawDeck.removeFirst();
    targetPile.add(movingCard);

    if (drawDeck.size() < numDraw && !yetToDraw.isEmpty()) {
      drawDeck.add(yetToDraw.remove(0));
    }
  }

  @Override
  public void discardDraw() {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    if (drawDeck.isEmpty()) {
      throw new IllegalStateException("No draw cards to discard");
    }

    yetToDraw.add(drawDeck.removeFirst());

    if (!yetToDraw.isEmpty()) {
      drawDeck.add(yetToDraw.remove(0));
    }
  }

  @Override
  public boolean isGameOver() {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    return getScore() == totalNumCards;
  }

  @Override
  public Card getCardAt(int pileNum, int card) {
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
    return pile.get(card);
  }

  @Override
  public boolean isCardVisible(int pileNum, int card) {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    if (pileNum < 0 || pileNum >= cascadePiles.size()) {
      throw new IllegalArgumentException("Invalid pile index");
    }
    return true;
  }

  //check to confirm if the move from the higher card to lower card is allowed
  private boolean isValidMove(KlondikeCardImp high, KlondikeCardImp low) {
    boolean redOne = high.getSuit() == Suit.HEARTS || high.getSuit() == Suit.DIAMONDS;
    boolean redTwo = low.getSuit() == Suit.HEARTS || low.getSuit() == Suit.DIAMONDS;
    boolean sameColor = redOne == redTwo;
    boolean reduceOne = high.getNum() - 1 == low.getNum();
    return sameColor && reduceOne;
  }

  //checks if run is valid (same suit and descending by one)
  private boolean isValidRun(List<KlondikeCardImp> run) {
    Suit suit = run.get(0).getSuit();

    for (int idx = 0; idx < run.size(); idx++) {
      if (run.get(idx).getSuit() != suit) {
        return false;
      }
      if (idx + 1 < run.size() && run.get(idx).getNum() - 1 != run.get(idx + 1).getNum()) {
        return false;
      }
    }
    return true;
  }
}