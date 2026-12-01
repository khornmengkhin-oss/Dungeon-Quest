/*
 * Dungeon Quest - The Floodgate Key
 * Assigned team member: San Seavy
 * Responsibility: Dungeon map, player movement, tile interactions
 */

public class DungeonMap {

    static int row = 1;
    static int column = 1;
    static int keys = 0;
    static int steps = 0;
    static boolean escaped = false;

    // The dungeon map. Each string represents one row.
    static char[][] map = {
        "##########".toCharArray(),
        "#..E.....#".toCharArray(),
        "#.######.#".toCharArray(),
        "#P.M.....#".toCharArray(),
        "#.###.##.#".toCharArray(),
        "#...#....#".toCharArray(),
        "#####.##.#".toCharArray(),
        "#P..M..###".toCharArray(),
        "#......BK#".toCharArray(),
        "##########".toCharArray()
    };

    // Display the map and player.
    static void showMap() {
        System.out.println();

        for (int r = 0; r < map.length; r++) {
            for (int c = 0; c < map[r].length; c++) {
                if (r == row && c == column) {
                    System.out.print('@');
                } else {
                    System.out.print(map[r][c]);
                }
            }
            System.out.println();
        }

        DungeonQuest.showStatus();
    }

    // Move the player if the next tile is accessible.
    static void move(String action) {
        int nextRow = row;
        int nextColumn = column;

        if (action.equals("W")) {
            nextRow--;
        } else if (action.equals("S")) {
            nextRow++;
        } else if (action.equals("A")) {
            nextColumn--;
        } else if (action.equals("D")) {
            nextColumn++;
        }

        // The outer walls prevent movement outside the map.
        char tile = map[nextRow][nextColumn];

        if (tile == '#') {
            System.out.println("A wall blocks the way.");
            return;
        }

        if (tile == 'E' && keys == 0) {
            System.out.println("The floodgate is locked. Find K first.");
            return;
        }

        // Win a fight before moving onto a monster's tile.
        if (tile == 'M' || tile == 'B') {
            int monster = DungeonCombat.findMonster(nextRow, nextColumn);

            boolean won = DungeonCombat.fight(monster);

            if (!won) {
                return;
            }
        }

        row = nextRow;
        column = nextColumn;
        steps++;

        enterTile(tile);
    }

    // Collect items, remove defeated monsters, or open the exit.
    static void enterTile(char tile) {
        if (tile == 'P') {
            DungeonQuest.potions++;
            System.out.println("You picked up a potion. Press P to drink it.");
        } else if (tile == 'K') {
            keys++;
            System.out.println("You found the brass key. Return to E.");
        } else if (tile == 'E') {
            escaped = true;
        }

        if (tile == 'P' || tile == 'K' || tile == 'M' || tile == 'B') {
            map[row][column] = '.';
        }
    }
}
