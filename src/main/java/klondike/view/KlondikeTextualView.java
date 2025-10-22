package klondike.view;

import java.io.IOException;
import java.util.List;
import klondike.model.hw02.Card;
import klondike.model.hw02.KlondikeModel;

/**
 * A textual view of the Klondike Game.
 */
public class KlondikeTextualView implements TextualView {
  private final KlondikeModel<?> model;
  private Appendable out;

  /**
   * Constructor which initializes the textual view for klondike.
   *
   * @param model which will be used to be represented.
   */
  public KlondikeTextualView(KlondikeModel<?> model) {
    if (model == null) {
      throw new IllegalArgumentException("Model cannot be null");
    }
    this.model = model;
  }

  /**
   * Constructor which includes Appendable initialization.
   *
   * @param model which will be used to be represented.
   * @param out which represents the appendable
   */
  public KlondikeTextualView(KlondikeModel<?> model, Appendable out) {
    if (model == null || out == null) {
      throw new IllegalArgumentException("Model and Appendable cannot be null");
    }
    this.model = model;
    this.out = out;
  }

  private String toStringHelper(String text) {
    if (text.length() == 1) {
      return "  " + text;
    } else if (text.length() == 2) {
      return " " + text;
    } else {
      return text;
    }
  }

  @Override
  public String toString() {
    String resultView = "";

    resultView += "Draw:";
    List<?> drawCards = model.getDrawCards();
    if (drawCards.isEmpty()) {
      resultView += " ";
    } else {
      for (int idx = 0; idx < drawCards.size(); idx++) {
        if (idx == 0) {
          resultView += " " + drawCards.get(idx).toString();
        } else {
          resultView += ", " + drawCards.get(idx).toString();
        }
      }
    }
    resultView += "\n";

    resultView += "Foundation:";
    for (int indxx = 0; indxx < model.getNumFoundations(); indxx++) {
      Card top = model.getCardAt(indxx);
      if (top == null) {
        resultView += " <none>";
      } else {
        resultView += " " + top.toString();
      }
      if (indxx < model.getNumFoundations() - 1) {
        resultView += ",";
      }
    }
    resultView += "\n";

    for (int row = 0; row < model.getNumRows(); row++) {
      String rowString = "";

      for (int pile = 0; pile < model.getNumPiles(); pile++) {
        int heiight = model.getPileHeight(pile);
        String block;

        if (heiight == 0) {
          if (row == 0) {
            block = "  X";
          } else {
            block = "   ";
          }
        } else {
          if (row < heiight) {
            if (model.isCardVisible(pile, row)) {
              block = toStringHelper(model.getCardAt(pile, row).toString());
            } else {
              block = toStringHelper("?");
            }
          } else {
            block = "   ";
          }
        }

        rowString += block;
      }

      int lastNonSpace = -1;
      for (int index = 0; index < rowString.length(); index++) {
        if (rowString.charAt(index) != ' ') {
          lastNonSpace = index;
        }
      }
      if (lastNonSpace >= 0) {
        rowString = rowString.substring(0, lastNonSpace + 1);
      } else {
        rowString = "";
      }

      resultView += rowString;

      if (row < model.getNumRows() - 1) {
        resultView += "\n";
      }
    }
    return resultView;
  }

  @Override
  public void render() throws IOException {
    out.append(this.toString()).append("\n");
  }
}