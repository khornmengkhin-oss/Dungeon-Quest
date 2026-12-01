/*
 * Dungeon Quest - The Floodgate Key
 * Assigned team member: Chamroeun Tithdaraleaphy
 * Responsibility: Monster information, difficulty, combat and damage
 */

public class DungeonCombat {

    static boolean hardMode = false;
    static boolean heavyStrike = false;

    // The same index in each array belongs to the same monster.
    static String[] monsterNames = {
        "Clay Hound", "Cave Bat", "Floodgate Guardian"
    };

    static int[] monsterRows = {3, 7, 8};
    static int[] monsterColumns = {3, 4, 7};
    static int[] monsterHP = {8, 7, 12};

    static final int GUARDIAN = 2;

    // Hard mode adds 6 HP to every monster and 2 damage.
    static void enableHardMode() {
        hardMode = true;

        for (int i = 0; i < monsterHP.length; i++) {
            monsterHP[i] = monsterHP[i] + 6;
        }
    }

    // Find a monster's index using its position.
    static int findMonster(int r, int c) {
        for (int i = 0; i < monsterRows.length; i++) {
            if (monsterRows[i] == r && monsterColumns[i] == c) {
                return i;
            }
        }
        return -1;
    }

    // Fight a monster or run away.
    static boolean fight(int monster) {
        while (DungeonQuest.hp > 0 && monsterHP[monster] > 0) {
            System.out.println(monsterNames[monster]
                    + " | Monster HP " + monsterHP[monster]);

            DungeonQuest.showStatus();

            String choice = DungeonQuest.readChoice("F fight or R run: ", "FR");

            if (choice.equals("")) {
                return false;
            }

            if (choice.equals("R")) {
                System.out.println("You step back.");
                return false;
            }

            // Player attack: random damage from 3 to 5.
            int hit = 3 + (int) (Math.random() * 3);
            monsterHP[monster] = monsterHP[monster] - hit;
            System.out.println("You hit for " + hit + ".");

            if (monsterHP[monster] <= 0) {
                System.out.println(monsterNames[monster] + " defeated.");
                return true;
            }

            // The living monster attacks back.
            int damage = enemyDamage(monster);
            DungeonQuest.hp = DungeonQuest.hp - damage;

            if (DungeonQuest.hp < 0) {
                DungeonQuest.hp = 0;
            }

            System.out.println("The monster hits for " + damage + ".");
        }

        return false;
    }

    // Calculate the monster attack damage.
    static int enemyDamage(int monster) {
        int damage;

        if (monster == GUARDIAN) {
            if (heavyStrike) {
                System.out.println("Guardian uses Stone Slam!");
                damage = 5;
                heavyStrike = false;
            } else {
                System.out.println("Guardian uses Shield Jab!");
                damage = 2;
                heavyStrike = true;
            }
        } else {
            // Normal monster: random damage from 2 to 4.
            damage = 2 + (int) (Math.random() * 3);
        }

        if (hardMode) {
            damage = damage + 2;
        }

        return damage;
    }
}
