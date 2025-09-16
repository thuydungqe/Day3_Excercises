package game.characters;

public class StatusEffect {
    private final String name;
    private int remainingTurns;
    private final boolean isBuff;

    private final int healthChangePerTurn;

    public StatusEffect(String name, int durationTurns, boolean isBuff, int healthChangePerTurn) {
        this.name = name;
        this.remainingTurns = durationTurns;
        this.isBuff = isBuff;
        this.healthChangePerTurn = healthChangePerTurn;
    }

    public String getName() { return name; }
    public boolean isBuff() { return isBuff; }
    public int getRemainingTurns() { return remainingTurns; }
    public void tick() { if (remainingTurns > 0) remainingTurns--; }
    public boolean expired() { return remainingTurns <= 0; }
    public int getHealthChangePerTurn() { return healthChangePerTurn; }

    @Override
    public String toString() {
        return name + " (" + remainingTurns + " turns, " + (isBuff? "buff":"debuff") + ")";
    }
}
