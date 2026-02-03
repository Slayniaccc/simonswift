import swiftbot.*; //Imports swiftbot resources. 

import java.util.*; //imports java utility resources. 

 

public class simonswift { //Specifies which file it is from. 

   

private static final SwiftBotAPI bot = SwiftBotAPI.INSTANCE; //Declares a single SwiftBot for this code. 

private static final Random rand = new Random(); //Declares a single random number generator for this code. 

 

/* 

* Colour mapping (RGB arrays) 

* 0 = RED, 1 = GREEN, 2 = BLUE, 3 = YELLOW 

*/ 

private static final int[][] RGB = { 

{255, 0, 0}, // RED LED. 

{0, 255, 0}, // GREEN LED. 

{0, 0, 255}, // BLUE LED. 

{255, 255, 0} // YELLOW LED. 

}; 

 

 

private static List<Integer> playerInput = new ArrayList<>(); // Stores pressed inputs each round. 

 

 

// Called by callbacks to add a colour input. 

private static void addInput(int colourIndex) { //Runs a method which is named “addInput” when called. 

playerInput.add(colourIndex); //Adds the value of “colourIndex” to the player’s input. 

} 

 

// Enable callbacks for A/B/X/Y buttons 

private static void enableInputButtons() { //Runs a method named “enableInputButtons” when called. 

//Each line here makes it so that when a specific button is pressed, it runs a method called “addInput” with a certain number. 

bot.enableButton(Button.A, () -> addInput(0)); 

bot.enableButton(Button.B, () -> addInput(1)); 

bot.enableButton(Button.X, () -> addInput(2)); 

bot.enableButton(Button.Y, () -> addInput(3)); 

} 

 

private static void disableInputButtons() { //Runs a method named “disableInputButtons” when called. 

bot.disableAllButtons(); //Disables all buttons on the Swiftbot. 

} 

 

// Shows one colour on underlights 

private static void showColour(int index) throws InterruptedException { //Runs a method named “showColour” when called and can be interrupted by another thread. 

bot.fillUnderlights(RGB[index]); //Calls a method “fillUnderlights” with an array which will randomly pick a colour for the under lights of swiftbot. 

Thread.sleep(700); //Delays the current thread by 700ms. 

bot.disableUnderlights(); //Calls a method named “disableUnderlights” which turns off the under lights of swiftbot. 

Thread.sleep(250); //Delays the current thread by 250ms. 

} 

 

// Shows the full sequence to the user 

private static void showSequence(int[] seq, int length) throws InterruptedException {  //Runs a method named “showSequence” which will need an integer array of sequences and integer of length. Can be interrupted by another thread. 

for (int i = 0; i < length; i++) { //For every integer “I" which is 0, while “I" is less than integer “length” it adds 1 to the value of “I”. 

showColour(seq[i]); //Calls method “showColour” with “seq” integer of value “i”. 

} 

} 

 

// Celebration dive (V-shape) 

private static void celebrationDive(int score) throws InterruptedException { //Runs a method named “celebrationDive” when called which requires an integer input and can be interrupted by another thread. 

 

int speed = (score < 5) ? 40 : Math.min(score * 10, 100); //Makes an integer “speed” which turns into an integer depending on score. If its true (score is less than 5) then the value of speed is 40. If its NOT true, then the score is multipled by 10 and caps at 100. 

 

flashRandomLEDs(6); //Calls a method “flashRandomLEDs” with a value of 6. 

 

bot.move(speed, speed, 1500); // forward 1 

bot.move(speed, -speed, 600); // right turn 

bot.move(speed, speed, 1500); // forward 2 

 

flashRandomLEDs(6); //Calls a method “flashRandomLEDs” with a value of 6. 

} 

 

private static void flashRandomLEDs(int times) throws InterruptedException { //Runs a method named “flashRandomLEDs” a certain times when called. Can be interrup-ted by another thread. 

for (int i = 0; i < times; i++) { //For every integer “I” while its less than “times” adds 1 to it. 

bot.fillUnderlights(RGB[rand.nextInt(4)]); //Calls a method “fillUnderlights” with an array which will randomly pick a colour for the under lights of swiftbot. 

Thread.sleep(200); //Delays the current thread by 200ms. 

bot.disableUnderlights(); //Calls a method named “disableUnderlights” which turns off the under lights of swiftbot. 

Thread.sleep(150); //Delays the current thread by 150ms. 

} 

} 

 

public static void main(String[] args) throws InterruptedException { //Entry point of the program. 

//throws InterruptedException needed because we use Thread.sleep(). 

 

System.out.println("=== Simon Swift Starting ==="); //Title screen displayed when the game begins saying “=== Simon Swift Starting ===" 

System.out.println("A=RED | B=GREEN | X=BLUE | Y=YELLOW"); //Prints "A=RED | B=GREEN | X=BLUE | Y=YELLOW" which are the inputs to help the player navigate. 

 

int[] sequence = new int[200]; //Array storing up to 200 colours that form the game’s full memory sequence.  

int round = 1; //Tracks which round the player is currently on (starts at round 1). 

int score = 0; //Tracks how many rounds the player has completed successfully . 

 

 

 

while (true) { // while its true it will execute the below code.  Infinite game loop – runs until the player loses or quits. 

sequence[round - 1] = rand.nextInt(4); //Add a new random colour (0-3) to the sequence at the next position. 

// 0 = RED, 1 = GREEN, 2 = BLUE, 3 = YELLOW   

 

System.out.println("\nRound " + round + " | Score " + score); //Prints the current round number and player’s score. 

System.out.println("Watch the sequence..."); //Informs the player that SwiftBot will now show the colour sequence by printing “Watch the sequence...”. 

showSequence(sequence, round); //Shows the colours from first round to the sequence array. 

 

// Prepare for input 

System.out.println("Repeat the sequence!"); //Prints “Repeat the sequence!”. 

playerInput.clear(); //Clears the player’s input. 

enableInputButtons(); //Calls the method named “enableInputButtons” that enables the input buttons. 

 

long start = System.currentTimeMillis(); //Makes an “long” integer which is the time in milliseconds. 

 

// Wait until player enters full sequence. 

while (playerInput.size() < round) { //While the Player hasn’t entered the full sequence related to the round number, it will run the below code. 

Thread.sleep(20); //Delays the current thread by 20ms. 

 

if (System.currentTimeMillis() - start > 10000) { //If 10 seconds pass with no full input, it will run the code below.  

System.out.println("Input timeout! Game Over."); //Player took too long -> end game.  

disableInputButtons(); //Turn off buttons. 

return; //End of program. 

} 

} 

 

disableInputButtons(); //Stop registering button pressed now that input is complete. 

 

for (int i = 0; i < round; i++) { //Loop over each colour in this round’s sequence. 

if (!Objects.equals(playerInput.get(i), sequence[i])) { //If the player’s button does not match the expected colour. 

System.out.println("Game Over!"); //Prints “Game Over!”. 

System.out.println("Final Score: " + score); //Prints the player’s final score. 

System.out.println("Final Round: " + round); //Prints the player’s final round number. 

 

if (score >= 5) celebrationDive(score); //If the score number is more than or equal to 5, then it calls method “celebrationDive” with the score number. 

return; //Exit the game because the user failed. 

} 

} 

 

score++; //The player has succeeded this round -> increase score. 

 

if (round % 5 == 0) { //If the round can be divided by 5 then the code below will run.  

 

System.out.println("Press A to quit or ANY other to continue (5s)"); //It notifies the player of the 5 second decision window. 

 

boolean decisionMade = false; //Tracks whether a button was pressed. 

long quitStart = System.currentTimeMillis(); //Time used to track the 5-Second timeout. 

 

bot.enableButton(Button.A, () -> { playerInput.add(99); }); //Pressing A means the player wants to QUIT (stored as code 99). 

//In the below 3 lines, Pressing B , X, or Y means the player wants to continue (Stored as 50). 

bot.enableButton(Button.B, () -> { playerInput.add(50); }); 

bot.enableButton(Button.X, () -> { playerInput.add(50); }); 

bot.enableButton(Button.Y, () -> { playerInput.add(50); }); 

 

while (!decisionMade && System.currentTimeMillis() - quitStart < 5000) { // Wait up to 5 seconds for the press A or another button. 

 

if (!playerInput.isEmpty()) { //If any button was pressed. 

int v = playerInput.get(0); //Get the stored value (99 = quit, 50 = continue. 

 

if (v == 99) { //If player pressed A = quit game. 

System.out.println("See you again champ!"); //Prints “See you again champ!”. 

System.out.println("Final Score: " + score); //Prints the final score of the player. 

System.out.println("Final Round: " + round); //Prints the final round of the player. 

 

if (score >= 5) celebrationDive(score); //Do celebration if score high enough. 

bot.disableAllButtons(); //Turn off all button before exiting. 

return; //Exit the program completely. 

} 

else { 

decisionMade = true; //Any other button pressed means continue playing. 

 

} 

 

} 

 

Thread.sleep(20); //Small delay to avoid checking buttons too rapidly. 

} 

 

bot.disableAllButtons(); //Turn off all the buttons after the decision time end  

} //End of the “every 5 rounds” decision block. 

 

round++; //Increase round number so that the next loop uses a longer sequence. 

 

} //End of the main loop (while true). 

} //End of the main () method. 

} //End of SimonSwift class. 