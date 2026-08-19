public class ArenaGame {

    // Constants
    static final int MAX_HEALTH = 100;
    static final double CRIT_CHANCE = 0.20;

    // Attack function
    public static int attack(int power, double critChance) {
        if (Math.random() < critChance) {
            System.out.println("CRITICAL HIT!");
            return power * 2;
        }
        return power;
    }

    // Health function
    public static int takeDamage(int health, int damage) {
        health -= damage;

        if (health < 0) {
            health = 0;
        }

        return health;
    }

    // Checks if a fighter is alive
    public static boolean isAlive(int health) {
        return health > 0;
    }

    // Prints fighter stats
    public static void printStats(String name, int health, double critChance, boolean hasShield) {
        System.out.println("=== FIGHTER STATS ===");
        System.out.println("Name: " + name);
        System.out.println("Health: " + health);
        System.out.println("Crit Chance: " + critChance);
        System.out.println("Shield Active: " + hasShield);
    }

    public static void main(String[] args) {

        // Fighter stats
        String fighterName = "Shadow Knight";
        int fighterHealth = MAX_HEALTH;
        int fighterPower = 25;
        double critChance = CRIT_CHANCE;
        boolean hasShield = true;

        // Opponent stats
        String opponentName = "Fire Wraith";
        int opponentHealth = 85;
        int opponentPower = 17;

        printStats(fighterName, fighterHealth, critChance, hasShield);

        System.out.println();
        System.out.println("=== OPPONENT ===");
        System.out.println("Name: " + opponentName);
        System.out.println("Health: " + opponentHealth);
        System.out.println("Power: " + opponentPower);

        System.out.println();
        System.out.println("=== BATTLE START ===");

        // Fighter attacks
        int damage = attack(fighterPower, critChance);
        opponentHealth = takeDamage(opponentHealth, damage);

        System.out.println(fighterName + " attacks for " + damage + " damage!");
        System.out.println(opponentName + " health: " + opponentHealth);

        // Opponent attacks
        if (isAlive(opponentHealth)) {
            int enemyDamage = opponentPower;

            if (hasShield) {
                enemyDamage /= 2;
                System.out.println("The shield reduces the damage!");
            }

            fighterHealth = takeDamage(fighterHealth, enemyDamage);

            System.out.println(opponentName + " attacks for " + enemyDamage + " damage!");
            System.out.println(fighterName + " health: " + fighterHealth);
        }

        System.out.println();

        if (isAlive(fighterHealth) && isAlive(opponentHealth)) {
            System.out.println("Both fighters are still standing!");
        } else if (isAlive(fighterHealth)) {
            System.out.println(fighterName + " wins!");
        } else {
            System.out.println(opponentName + " wins!");
        }
    }
}
