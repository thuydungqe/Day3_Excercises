package game.characters;

import java.util.*;

public abstract class GameCharacter {
    private final String name;
    private int level;
    private int health;
    private int maxHealth;
    private int mana;
    private int maxMana;
    private final Map<StatType, Integer> baseStats = new EnumMap<>(StatType.class);
    private final List<Ability> abilities = new ArrayList<>();
    private final Inventory inventory;
    private Equipment equipment;
    private final List<StatusEffect> activeEffects = new ArrayList<>();

    protected GameCharacter(String name, int maxHealth, int maxMana) {
        this.name = name;
        this.level = 1;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.maxMana = maxMana;
        this.mana = maxMana;

        Arrays.stream(StatType.values()).forEach(s -> baseStats.put(s, 5));
        this.inventory = new Inventory(10);
    }


    public String getName() { return name; }
    public int getLevel() { return level; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getMana() { return mana; }
    public int getMaxMana() { return maxMana; }
    public Map<StatType,Integer> getBaseStats(){ return Collections.unmodifiableMap(baseStats); }
    public List<Ability> getAbilities(){ return Collections.unmodifiableList(abilities); }
    public List<StatusEffect> getActiveEffects(){ return Collections.unmodifiableList(activeEffects); }
    public Inventory getInventory(){ return inventory; }
    public Equipment getEquipment(){ return equipment; }
    public void setEquipment(Equipment e){ this.equipment = e; }


    public int getStat(StatType s) { return baseStats.getOrDefault(s, 0); }
    public void addStatPoint(StatType s, int points) {
        baseStats.put(s, getStat(s) + points);
    }


    public boolean isAlive() { return health > 0; }

    public void receiveDamage(int dmg) {
        int reduced = (int)Math.round(dmg * (1.0 - calculateDamageReduction()));
        health -= Math.max(0, reduced);
        if (health < 0) health = 0;
    }

    public void heal(int amount) {
        health += amount;
        if (health > maxHealth) health = maxHealth;
    }

    public boolean spendMana(int amount) {
        if (mana < amount) return false;
        mana -= amount;
        return true;
    }

    public void regenMana(int amount) {
        mana = Math.min(maxMana, mana + amount);
    }

    public void restoreAllCooldowns() {
        for (Ability a : abilities) {
            while (!a.isReady()) a.tickCooldown();
        }
    }

    public void tickTurn() {

        for (Ability a : abilities) a.tickCooldown();
        Iterator<StatusEffect> it = activeEffects.iterator();
        while (it.hasNext()) {
            StatusEffect se = it.next();
            if (se.getHealthChangePerTurn() != 0) {
                if (se.isBuff()) heal(se.getHealthChangePerTurn());
                else receiveDamage(Math.abs(se.getHealthChangePerTurn()));
            }
            se.tick();
            if (se.expired()) it.remove();
        }
    }

    public void addStatus(StatusEffect se) {
        activeEffects.add(se);
    }

    public void addAbility(Ability a) { abilities.add(a); }


    public abstract void performBasicAttack(GameCharacter target);
    public abstract void useAbility(Ability ability, GameCharacter target);
    public abstract double calculateDamageReduction(); // value 0.0 - 0.9, etc


    public void levelUp() {
        level++;
        maxHealth += 10;
        health = maxHealth;
        maxMana += 5;
        mana = maxMana;

        addStatPoint(StatType.VITALITY, 1);
        addStatPoint(StatType.STRENGTH, 1);
        addStatPoint(StatType.AGILITY, 1);
    }

    public void allocateStatPoint(StatType stat) {
        addStatPoint(stat, 1);
    }

    @Override
    public String toString() {
        return name + " L" + level + " HP:" + health + "/" + maxHealth + " MP:" + mana + "/" + maxMana;
    }
}
