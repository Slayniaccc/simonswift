import swiftbot.*; // Imports swiftbot resources
import java.util.*; // Imports java utility resources

public class simonswift { // Specifies which file it is from

    private static final SwiftBotAPI bot = SwiftBotAPI.INSTANCE; // Declares a single SwiftBot
    private static final Random rand = new Random(); // Declares a random number generator

    /*
     * Colour mapping (RGB arrays)
     * 0 = RED, 1 = GREEN, 2 = BLUE, 3 = YELLOW
     */
    private static final int[][] RGB = {
        {255, 0, 0},     // RED LED
        {0, 255, 0},     // GREEN LED
        {0, 0, 255},     // BLUE LED
        {255, 255, 0}    // YELLOW LED
    };

    private static List<Integer> playerInput = new ArrayList<>(); // Stores pressed inputs

    // Called by callbacks to add a colour input
    private static void addInput(int colourIndex) {
        playerInput.add(colourIndex);
    }

    // Enable callbacks for A/B/X/Y buttons
    private static void enableInputButtons() {
        bot.enableButton(Button.A, () -> addInput(0));
        bot.enableButton(Button.B, () -> addInput(1));
        bot.enableButton(Button.X, () -> addInput(2));
        bot.enableButton(Button.Y, () -> addInput(3));
    }

    private static void disableInputButtons() {
        bot.disableAllButtons();
    }

    // Shows one colour on underlights
    private static void showColour(int index) throws InterruptedException {
        bot.fillUnderlights(RGB[index]);
        Thread.sleep(700);
        bot.disableUnderlights();
        Thread.sleep(250);
    }

    // Shows the full sequence to the user
    private static void showSequence(int[] seq, int length) throws InterruptedException {
        for (int i = 0; i < length; i++) {
            showColour(seq[i]);
        }
    }

    // Celebration dive (V-shape)
    private static void celebrationDive(int score) throws InterruptedException {
        int speed = (score < 5) ? 40 : Math.min(score * 10, 100);

        flashRandomLEDs(6);

        bot.move(speed, speed, 1500);
        bot.move(speed, -speed, 600);
        bot.move(speed, speed, 1500);

        flashRandomLEDs(6);
    }

    private static void flashRandomLEDs(int times) throws InterruptedException {
        for (int i = 0; i < times; i++) {
            bot.fillUnderlights(RGB[rand.nextInt(4)]);
            Thread.sleep(200);
            bot.disableUnderlights();
            Thread.sleep(150);
        }
    }

    public static void main(String[] args) throws InterruptedException {

        System.out.println("=== Simon Swift Starting ===");
        System.out.println("A=RED | B=GREEN | X=BLUE | Y=YELLOW");

        int[] sequence = new int[200];
        int round = 1;
        int score = 0;

        while (true) {

            sequence[round - 1] = rand.nextInt(4);

            System.out.println("\nRound " + round + " | Score " + score);
            System.out.println("Watch the sequence...");
            showSequence(sequence, round);

            System.out.println("Repeat the sequence!");
            playerInput.clear();
            enableInputButtons();

            long start = System.currentTimeMillis();

            while (playerInput.size() < round) {
                Thread.sleep(20);

                if (System.currentTimeMillis() - start > 10000) {
                    System.out.println("Input timeout! Game Over.");
                    disableInputButtons();
                    return;
                }
            }

            disableInputButtons();

            for (int i = 0; i < round; i++) {
                if (!Objects.equals(playerInput.get(i), sequence[i])) {
                    System.out.println("Game Over!");
                    System.out.println("Final Score: " + score);
                    System.out.println("Final Round: " + round);

                    if (score >= 5) {
                        celebrationDive(score);
                    }
                    return;
                }
            }

            score++;

            if (round % 5 == 0) {

                System.out.println("Press A to quit or ANY other to continue (5s)");

                boolean decisionMade = false;
                long quitStart = System.currentTimeMillis();

                bot.enableButton(Button.A, () -> playerInput.add(99));
                bot.enableButton(Button.B, () -> playerInput.add(50));
                bot.enableButton(Button.X, () -> playerInput.add(50));
                bot.enableButton(Button.Y, () -> playerInput.add(50));

                while (!decisionMade && System.currentTimeMillis() - quitStart < 5000) {

                    if (!playerInput.isEmpty()) {
                        int v = playerInput.get(0);

                        if (v == 99) {
                            System.out.println("See you again champ!");
                            System.out.println("Final Score: " + score);
                            System.out.println("Final Round: " + round);

                            if (score >= 5) {
                                celebrationDive(score);
                            }
                            bot.disableAllButtons();
                            return;
                        } else {
                            decisionMade = true;
                        }
                    }

                    Thread.sleep(20);
                }

                bot.disableAllButtons();
            }

            round++;
        }
    }
}
