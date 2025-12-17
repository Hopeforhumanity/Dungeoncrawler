import java.util.Random;
import java.util.Scanner;

public class entityCode {
//array for storing gold 
    private static int[] goldPerTurn = new int[5]; 
    private static String characterName;

    public static void main(String[] args) {

        displayMenu();
        createCharacter();

        for (int turn = 1; turn <= 5; turn++) {
            System.out.println("--- Turn " + turn + " ---");
            System.out.println("Choose a room (1-4):");

            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();

            enterRoom(choice, turn - 1);  // <-- pass index (0–4)
        }

        endOfJourney();
    }


    //this area is the initial display menu for the game 
    public static void displayMenu() {
        System.out.println("Welcome to The Game");
        System.out.println("Do you dare enter the dungeon?");
        System.out.println();
        System.out.println("1. Dive for Treasure!");
        System.out.println("2. No, I am a chicken");
        System.out.println("3. Explain the rules");

        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();

        if (start == 1) {
            System.out.println("You have entered the depths...");
        } else if (start == 2) {
            System.out.println("Sorry, no chickens allowed.");
            System.exit(0);
        } else if (start == 3) {
            playerMenu();
        }
    }

    //menu for rules of the game that can be asked for by user
    public static void playerMenu() {
        System.out.println("Welcome to the rules of the game!");
        System.out.println("Each turn you enter a room, and something may appear.");
        System.out.println("Fight, explore, or flee—but survive!");
        System.out.println("Choose rooms 1-4 higher the room higher the possible rewards!");
        System.out.println();
    }


    //this area creates and stores your characters name 
    public static void createCharacter() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a name for your character:");
        characterName = sc.nextLine();
        System.out.println("Your journey begins, " + characterName + "...");
    }



    // Summoner RNG
    public static void summoner(int turnIndex) {
        int roll = rollDice1000();

        if (roll <= 5) {
            System.out.println("Cthulu has been summoned!");
            Cthulu();
        } 
        else if (roll <= 450) {
            System.out.println("A chest has appeared!");
            chest(turnIndex);
        } 
        else if (roll <= 950) {
            System.out.println("A skeleton appears!");
            skeleton(turnIndex);
        } 
        else {
            System.out.println("A dragon towers above you!");
            dragon(turnIndex);
        }
    }




  //these tracks the room you enter and uses rng to determine what happens 
    public static void enterRoom(int roomChoice, int turnIndex) {

        System.out.println("You enter Room " + roomChoice + "...");
        System.out.println();

        switch (roomChoice) {

            case 1:
                if (rollDice4() < 4) {
                    int gold = goldRoll();
                    goldPerTurn[turnIndex] += gold;
                    System.out.println("You found a small pile of " + gold + " gold!");
                } else {
                    summoner(turnIndex);
                }
                break;

            case 2:
                if (rollDice20() < 11) {
                    int gold2 = goldRoll() + goldRoll() + goldRoll();
                    goldPerTurn[turnIndex] += gold2;
                    System.out.println("You collect " + gold2 + " gold!");
                } else {
                    summoner(turnIndex);
                }
                break;

            case 3:
                if (rollDice100() < 20) {
                    int gold3 = goldRoll() + goldRoll() + goldRoll() + goldRoll();
                    goldPerTurn[turnIndex] += gold3;
                    System.out.println("You collect " + gold3 + " gold!");
                } else {
                    summoner(turnIndex);
                }
                break;

            case 4:
                if (rollDice1000() < 100) {
                    int gold4 = goldRoll() * 5;
                    goldPerTurn[turnIndex] += gold4;
                    System.out.println("You gained " + gold4 + " gold!");
                } else {
                    summoner(turnIndex);
                }
                break;

            default:
                System.out.println("Invalid room choice. Pick 1-4 next time.");
                break;
        }

        System.out.println();
    }


  //summons a skeleton
    public static void skeleton(int turnIndex) {
        int roll = rollDice100();
        System.out.println("Skeleton roll: " + roll);

        if (roll <= 20) {
            int loss = smallGoldRoll();
            goldPerTurn[turnIndex] -= loss;
            System.out.println("The skeleton steals " + loss + " gold!");
        } else {
            goldPouch(turnIndex);
        }
    }

//summons the dragon 
    public static void dragon(int turnIndex) {
        int roll = rollDice100();
        System.out.println("Dragon roll: " + roll);

        if (roll <= 20) {
            goldPouch(turnIndex);
        } else {
            int loss = smallGoldRoll();
            goldPerTurn[turnIndex] -= loss;
            System.out.println("The dragon melts " + loss + " gold!");
        }
    }

//chest summoner 
    public static void chest(int turnIndex) {
        int roll = rollDice100();
        System.out.println("Chest roll: " + roll);

        if (roll <= 30) {
            mimic(turnIndex);
        } else {
            goldPouch(turnIndex);
        }
    }

//summons the mimic if the rng summons it after a chest
    public static void mimic(int turnIndex) {
        int roll = rollDice20();
        System.out.println("Mimic roll: " + roll);

        if (roll < 6) {
            int loss = smallGoldRoll();
            goldPerTurn[turnIndex] -= loss;
            System.out.println("The mimic steals " + loss + " gold!");
        } else {
            goldPouch(turnIndex);
        }
    }

//summoner for cthulu that ends the game if summoned
    public static void Cthulu() {
        System.out.println("Reality collapses around you...");
        System.out.println("Game over!");
        System.exit(0);
    }


  //dice rolling for various encounters

    public static int rollDice1000() { return new Random().nextInt(1000) + 1; }
    public static int rollDice100() { return new Random().nextInt(100) + 1; }
    public static int rollDice20() { return new Random().nextInt(20) + 1; }
    public static int rollDice4() { return new Random().nextInt(4) + 1; }
    public static int goldRoll() { return new Random().nextInt(25) + 1; }
    public static int smallGoldRoll() { return new Random().nextInt(5) + 1; }


    
    public static void goldPouch(int turnIndex) {
        int foundGold = goldRoll();
        goldPerTurn[turnIndex] += foundGold;
        System.out.println("You found " + foundGold + " gold!");
    }



//this displays the end of journey route
//says game over and counts your gold as a form of scoring

    public static void endOfJourney() {
        System.out.println("Your journey is over.");
        int totalGold = 0;

        for (int i = 0; i < goldPerTurn.length; i++) {
            System.out.println("Turn " + (i + 1) + ": " + goldPerTurn[i] + " gold");
            totalGold += goldPerTurn[i];
        }

        System.out.println("Total gold collected: " + totalGold);

        if (totalGold >= 125) {
            System.out.println(characterName + " has escaped with " + totalGold + " gold!");
        } else {
            System.out.println(characterName + " failed to escape with the required gold!");
        }

        System.out.println("Thank you for running the dungeon" + characterName + "!");
        System.exit(0);
    }

}
