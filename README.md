# Dungeon Quest: The Floodgate Key

A small, text-based Java dungeon game for a beginner programming project. Explore the dungeon, defeat its monsters, find the brass key, and return to the exit before the rising river floods the village.

## Features

- A 10 × 10 dungeon displayed in the terminal.
- Normal and Hard difficulty. Hard mode gives each monster 6 extra HP and adds 2 damage to monster attacks.
- Turn-based fights against two monsters and the Floodgate Guardian. Player attacks deal 3–5 random damage.
- Potions that restore up to 8 HP, with player health capped at 24.
- A locked exit that opens after the brass key is collected.
- Simple keyboard input, status display, and the option to run from a fight.

## Requirements

- JDK 8 or newer, with `javac` and `java` available in the terminal.

## Compile and run

Run these commands from the project directory:

```sh
javac DungeonQuest.java DungeonMap.java DungeonCombat.java
java DungeonQuest
```

The first command compiles the three classes. The second starts the game. Compiled `.class` files are ignored by Git.

## Testing

There is no automated test suite yet. Compile and run the game, then complete the repeatable cases assigned in the team responsibilities below. Keep test changes beginner-friendly and avoid adding a dependency unless the team agrees to use it.

## How to play

1. Choose `1` for Normal or `2` for Hard.
2. Move with `W` (up), `A` (left), `S` (down), or `D` (right).
3. Press `P` to drink a potion when you have one.
4. In combat, press `F` to fight or `R` to run.
5. Find the `K` tile, defeat the guardian (`B`), and return to the exit (`E`).
6. Press `Q` at a movement prompt to end the expedition.

Map symbols: `@` player, `#` wall, `.` floor, `E` exit, `M` monster, `B` boss, `P` potion, and `K` key.

## Source files

| File | Responsibility |
| --- | --- |
| `DungeonQuest.java` | Starts the game, reads commands, tracks player health and potions, and prints status. |
| `DungeonMap.java` | Stores and displays the map, moves the player, and handles tiles and the exit. |
| `DungeonCombat.java` | Stores monster data, sets difficulty, runs fights, and calculates damage. |

## Team responsibilities and remaining work

Each member owns one part of the program. The follow-up tasks below give each person one focused improvement area and one focused testing area.

| Member | Area | Improvement task | Testing task |
| --- | --- | --- | --- |
| Khorn Mengkhin | Main game, input, health, and potions (`DungeonQuest.java`) | Review prompts and end-of-input behavior; keep the difficulty instructions explicit about both Hard mode bonuses. | Check invalid commands, `Q`, end-of-input, using a potion with none, using one at full HP, and partial healing near 24 HP. |
| San Seavy | Map, movement, and tile interactions (`DungeonMap.java`) | Add a simple bounds/layout guard so later map edits cannot cause an invalid array access. | Check movement into walls, ordinary movement and step count, the locked exit, collecting the key, and escaping. |
| Chamroeun Tithdaraleaphy | Monsters, difficulty, and combat (`DungeonCombat.java`) | Review monster lookup and combat state so inconsistent monster data fails safely; keep the Hard mode rules clear. | Check fighting and running, normal monster damage, the guardian's alternating attacks, Hard mode bonuses, and defeat at 0 HP. |

Keep changes small and within the assigned class where practical. If a fix touches another member's area, discuss it first and make the shared change in a small, clearly described commit.

## GitHub collaboration and commit plan

Repository: [khornmengkhin-oss/Dungeon-Quest](https://github.com/khornmengkhin-oss/Dungeon-Quest).

The initial snapshot should be recorded on the date it is actually published. It does not recreate undocumented past contributions. Every later commit should be made by the member who performs that work, using that member's GitHub account and current commit date.

Before committing, each member should accept their repository invitation, clone the project, and set their own Git identity. Use an email verified on their account, or the account's GitHub-provided `noreply` address:

```sh
git clone https://github.com/khornmengkhin-oss/Dungeon-Quest.git
cd Dungeon-Quest
git config user.name "Your name"
git config user.email "YOUR_VERIFIED_GITHUB_EMAIL"
git config user.name
git config user.email
```

GitHub's guides explain [setting your Git username](https://docs.github.com/en/get-started/git-basics/setting-your-username-in-git) and [setting your commit email](https://docs.github.com/en/account-and-profile/how-tos/email-preferences/setting-your-commit-email-address). Use your own GitHub account for authentication. Do not share credentials, set another person's name or email, or override commit dates. Keep your computer clock correct; normal commits use its current time. GitHub associates a commit with an account when its email matches an address on that account.

For each task, create a branch, commit only the files for that task, and push the branch:

```sh
git switch -c feature/short-task-name
# make and review your change
git diff
git add <files-for-this-task>
git commit -m "type: concise description"
git push -u origin feature/short-task-name
```

Suggested small commits:

| Member | Commit message | Scope |
| --- | --- | --- |
| Khorn Mengkhin | `fix: clarify difficulty and input prompts` | Prompt or input improvements in the main game. |
| Khorn Mengkhin | `test: check input and potion behavior` | Tests or a recorded, repeatable check for the assigned input and potion cases. |
| San Seavy | `fix: guard dungeon movement at map boundaries` | Safe movement and map-layout checks. |
| San Seavy | `test: check map movement and exit rules` | Tests or a recorded, repeatable check for map interactions. |
| Chamroeun Tithdaraleaphy | `fix: handle missing monster data safely` | A focused guard around monster lookup or combat state. |
| Chamroeun Tithdaraleaphy | `test: check normal and hard combat` | Tests or a recorded, repeatable check for combat outcomes and difficulty. |

Use the commit messages that match the work actually completed. A member should not make commits under another member's identity; review and credit contributions through pull requests and GitHub's normal authorship records.

## Suggested one-week work plan

These are target dates starting today, December 1, 2026. They are a plan for future genuine contributions, not past commit dates. Move a task if a member is unavailable; create and push each commit only when its work is complete.

| Date | Member(s) | Planned work |
| --- | --- | --- |
| 2026-12-01 | Khorn Mengkhin | Publish the current project snapshot with a truthful initial-import commit. |
| 2026-12-02 | San Seavy | Add a simple map bounds/layout guard. |
| 2026-12-03 | Chamroeun Tithdaraleaphy | Guard combat against missing monster data. |
| 2026-12-04 | Khorn Mengkhin | Clarify prompts and check input and potion cases. |
| 2026-12-05 | San Seavy | Check movement, walls, key pickup, and exit behavior. |
| 2026-12-06 | Chamroeun Tithdaraleaphy | Check normal and hard combat outcomes. |
| 2026-12-07 | All members | Review pull requests, resolve issues, and complete a full game playthrough. Each person commits any changes they make under their own identity. |
