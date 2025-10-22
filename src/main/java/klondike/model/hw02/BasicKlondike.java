package klondike.model.hw02;

import java.util.ArrayList;
import java.util.List;
import klondike.model.hw04.AbstractKlondike;

/**
 * An implementation of the Klondike Game Model.
 */
public class BasicKlondike extends AbstractKlondike {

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
  public void discardDraw() {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started yet");
    }
    if (drawDeck.isEmpty()) {
      throw new IllegalStateException("No draw cards to discard");
    }

    int toDiscard = Math.min(numDraw, drawDeck.size());
    for (int i = 0; i < toDiscard; i++) {
      yetToDraw.add(drawDeck.removeFirst());
    }

    int refillAmt = Math.min(numDraw, yetToDraw.size());
    for (int i = 0; i < refillAmt; i++) {
      drawDeck.add(yetToDraw.remove(0));
    }
  }

  @Override
  public boolean isGameOver() {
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
    if (!isCardVisible(pileNum, card)) {
      throw new IllegalArgumentException("Card at this position is not visible");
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
    return cascadePiles.get(pileNum).isVisible(card);
  }
}