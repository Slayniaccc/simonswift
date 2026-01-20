import swiftbot.*;
import java.util.*;

public class simonswift {

    private static final SwiftBotAPI bot = SwiftBotAPI.INSTANCE;
    private static final Random rand = new Random();

    private static final int[][] RGB = {
        {255, 0, 0},
        {0, 255, 0},
        {0, 0, 255},
        {255, 255, 0}
    };

    private static List<Integer> playerInput = new ArrayList<>();

    private static void addInput(int colourIndex) {
        playerInput.add(colourIndex);
    }

    private static void enableInputButtons() {
        bot.enableButton(Button.A, () -> addInput(0));
        bot.enableButton(Button.B, () -> addInput(1));
        bot.enableButton(Button.X, () -> addInput(2));
        bot.enableButton(Button.Y, () -> addInput(3));
    }

    private static void disableInputButtons() {
        bot.disableAllButtons();
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Simon Swift Starting ===");
        System.out.println("A=RED | B=GREEN | X=BLUE | Y=YELLOW");
    }
}
