package klondike;

import java.io.StringReader;
import klondike.controller.KlondikeTextualController;
import org.junit.Test;

/**
 * Tests for KlondikeController.
 */
public class KlondikeControllerTests {

  @Test(expected = IllegalArgumentException.class)
  public void testNullConstructorModel() {
    new KlondikeTextualController(null, new StringBuilder());
  }

  @Test(expected = IllegalArgumentException.class)
  public void testNullConstructor() {
    new KlondikeTextualController(new StringReader(""), null);
  }


  @Test(expected = IllegalArgumentException.class)
  public void testPlayGameNullModel() {
    new KlondikeTextualController(new StringReader("q\n"), new StringBuilder())
        .playGame(null, null, false, 7, 3);
  }
}
