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
      if (!(descendingByOne(run) && allSameSuit(run))) {
        throw new IllegalStateException("Run must be same suit and descending by 1");
      }
    }

    KlondikeCardImp firstMoving = (KlondikeCardImp) movingCards.get(0);

    Pile targetPile = cascadePiles.get(destPile);

    if (targetPile.isEmpty()) {
    } else {
      KlondikeCardImp destTop = (KlondikeCardImp) targetPile.top();
      if (!(sameColor(destTop, firstMoving) && reduceOne(destTop, firstMoving))) {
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
      if (!(sameColor(destTop, movingCard) && reduceOne(destTop, movingCard))) {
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

  //helper to check if same color
  private boolean sameColor(KlondikeCardImp eg1, KlondikeCardImp eg2) {
    boolean redA = eg1.getSuit() == Suit.HEARTS || eg1.getSuit() == Suit.DIAMONDS;
    boolean redB = eg2.getSuit() == Suit.HEARTS || eg2.getSuit() == Suit.DIAMONDS;
    return redA == redB;
  }

  //checks if higher card number is one more than lower card number
  private boolean reduceOne(KlondikeCardImp high, KlondikeCardImp low) {
    return high.getNum() - 1 == low.getNum();
  }

  //checks if within run of cards all cards are descending by one
  private boolean descendingByOne(List<KlondikeCardImp> run) {
    for (int idx = 0; idx + 1 < run.size(); idx++) {
      if (!reduceOne(run.get(idx), run.get(idx + 1))) {
        return false;
      }
    }
    return true;
  }

  //checks if all cards are the same suit
  private boolean allSameSuit(List<KlondikeCardImp> run) {
    Suit suit = run.get(0).getSuit();
    for (KlondikeCardImp cardd : run) {
      if (cardd.getSuit() != suit) {
        return false;
      }
    }
    return true;
  }
}