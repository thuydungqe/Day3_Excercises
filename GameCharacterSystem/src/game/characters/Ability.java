package game.characters;

public class Ability {
    private final String name;
    private final int manaCost;
    private final int cooldownTurns;
    private int remainingCooldown;
    private final AbilityTarget targetType;

    public enum AbilityTarget { SELF, ALLY, ENEMY }

    public Ability(String name, int manaCost, int cooldownTurns, AbilityTarget targetType) {
        this.name = name;
        this.manaCost = manaCost;
        this.cooldownTurns = cooldownTurns;
        this.remainingCooldown = 0;
        this.targetType = targetType;
    }

    public String getName() { return name; }
    public int getManaCost() { return manaCost; }
    public boolean isReady() { return remainingCooldown <= 0; }

    public void use() {
        this.remainingCooldown = cooldownTurns;
    }

    public void tickCooldown() {
        if (remainingCooldown > 0) remainingCooldown--;
    }

    public int getRemainingCooldown() { return remainingCooldown; }
    public AbilityTarget getTargetType() { return targetType; }

    @Override
    public String toString() {
        return name + " (mana:" + manaCost + ", cd:" + cooldownTurns + ", left:" + remainingCooldown + ")";
    }
}
