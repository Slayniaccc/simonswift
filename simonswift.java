import swiftbot.*;
import java.util.*;

public class simonswift {

    private static final SwiftBotAPI bot = SwiftBotAPI.INSTANCE;
    private static final Random rand = new Random();

    /*
     * Colour mapping (RGB arrays)
     * 0 = RED, 1 = GREEN, 2 = BLUE, 3 = YELLOW
     */
    private static final int[][] RGB = {
        {255, 0, 0},
        {0, 255, 0},
        {0, 0, 255},
        {255, 255, 0}
    };

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Simon Swift Starting ===");
        System.out.println("A=RED | B=GREEN | X=BLUE | Y=YELLOW");
    }
}
