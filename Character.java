package game;

class Character {
    private String name;
    private int health;
    private int XP;

    public Character(String name, int health) {
        this.name = name;
        this.health = health;
        this.XP = 100;
    }

    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0; // Ensure health doesn't go below 0
        }
    }

    public void addXp(int additionalXP) {
        this.XP += additionalXP;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getXp() {
        return XP;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void setAlive(boolean alive) {
        this.health = alive ? this.health : 0; // Set health to 0 if not alive
    }

    public void setHealth(int health) {
        if (health < 0) {
            this.health = 0; // Ensure health doesn't go below 0
        } else if (health > 100) {
            this.health = 100; // Cap health at 100
        } else {
            this.health = health; // Set health to the specified value
        }
    }
}