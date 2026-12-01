/*
 * Dungeon Quest - The Floodgate Key
 * Assigned team member: Khorn Mengkhin
 * Responsibility: Main game, user input, player health and potions
 */

import java.util.Scanner;

public class DungeonQuest {

    static Scanner input = new Scanner(System.in);
    static final int MAX_HP = 24;
    static int hp = MAX_HP;
    static int potions = 0;
    static boolean inputClosed = false;

    // Start the game and control the main game loop.
    public static void main(String[] args) {

        System.out.println("DUNGEON QUEST | The Floodgate Key");
        System.out.println("The river is rising. Defeat the guardian at the bottom, take the brass key and open the floodgate!");
        System.out.println("1 = Normal, 2 = Hard (tougher monsters, 2 extra damage)");

        String mode = readChoice("Choose difficulty: ", "12");
        if (mode.equals("")) {
            return;
        }

        if (mode.equals("2")) {
            DungeonCombat.enableHardMode();
        }

        System.out.println("@ you   # wall   . floor   E exit   M monster   B boss   P potion   K key");

        while (hp > 0 && !DungeonMap.escaped && !inputClosed) {
            DungeonMap.showMap();

            String action = readChoice("W/A/S/D move, P drink, Q quit: ", "WASDPQ");

            if (action.equals("Q") || action.equals("")) {
                break;
            } else if (action.equals("P")) {
                drinkPotion();
            } else {
                DungeonMap.move(action);
            }
        }

        if (DungeonMap.escaped) {
            System.out.println("The floodgate opens. The village is safe!");
        } else if (hp == 0) {
            System.out.println("You fell in the dungeon. Game over.");
        } else {
            System.out.println("Expedition ended.");
        }

        showStatus();
    }

    // Read a valid command.
    static String readChoice(String prompt, String allowed) {
        while (true) {
            System.out.print(prompt);

            if (!input.hasNextLine()) {
                inputClosed = true;
                return "";
            }

            String choice = input.nextLine().trim().toUpperCase();

            if (choice.length() == 1 && allowed.contains(choice)) {
                return choice;
            }

            System.out.println("Please enter one of these: " + allowed);
        }
    }

    // Show the current player status.
    static void showStatus() {
        System.out.println("HP " + hp + "/" + MAX_HP
                + " | Potions " + potions
                + " | Keys " + DungeonMap.keys
                + " | Steps " + DungeonMap.steps);
    }

    // Use a potion to recover up to 8 HP.
    static void drinkPotion() {
        if (potions == 0) {
            System.out.println("Your bag has no potion.");
        } else if (hp == MAX_HP) {
            System.out.println("HP is full. Potion kept.");
        } else {
            int healed = 8;

            if (hp + healed > MAX_HP) {
                healed = MAX_HP - hp;
            }

            hp = hp + healed;
            potions--;

            System.out.println("You recover " + healed + " HP.");
        }
    }
}
