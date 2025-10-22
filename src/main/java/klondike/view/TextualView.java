package klondike.view;

import java.io.IOException;

/**
 * Interface to represent the textual view and its required methods.
 */
public interface TextualView {
  /**
   * Renders the model.
   *
   * @throws IOException if rendering doesn't work.
   */
  void render() throws IOException;
}