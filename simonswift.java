import swiftbot.*;
import java.util.*;

public class simonswift {
        private static final SwiftBotAPI bot = SwiftBotAPI.INSTANCE;
  private static final Random rand = new Random();
  private static final int[][] RGB = {
        {255, 0, 0},   // RED
        {0, 255, 0},   // GREEN
        {0, 0, 255},   // BLUE
        {255, 255, 0}  // YELLOW
    };

    private static List<Integer> playerInput = new ArrayList<>();
    private static void addInput(int colourIndex) {
        playerInput.add(colourIndex);
    }
  private static void enableInputButtons() {
    }

}
