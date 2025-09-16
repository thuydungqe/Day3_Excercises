package game.characters;

public class Archer extends GameCharacter {
    public Archer(String name) {
        super(name, 90, 40);
        addStatPoint(StatType.AGILITY, 6);
        addStatPoint(StatType.STRENGTH, 1);

        addAbility(new Ability("Piercing Arrow", 8, 2, Ability.AbilityTarget.ENEMY));
        addAbility(new Ability("Rain of Arrows", 12, 4, Ability.AbilityTarget.ENEMY));
    }

    @Override
    public void performBasicAttack(GameCharacter target) {
        int dmg = 6 + getStat(StatType.AGILITY);
        target.receiveDamage(dmg);
        System.out.println(getName() + " shoots arrow at " + target.getName() + " for " + dmg);
    }

    @Override
    public void useAbility(Ability ability, GameCharacter target) {
        if (!getAbilities().contains(ability)) { System.out.println("Ability not known."); return; }
        if (!ability.isReady()) { System.out.println(ability.getName() + " is on cooldown."); return; }
        if (!spendMana(ability.getManaCost())) { System.out.println("Not enough mana."); return; }

        if ("Piercing Arrow".equals(ability.getName())) {
            int dmg = 14 + getStat(StatType.AGILITY);
            target.receiveDamage(dmg);
            ability.use();
            System.out.println(getName() + " fires Piercing Arrow for " + dmg);
        } else if ("Rain of Arrows".equals(ability.getName())) {

            ability.use();
            System.out.println(getName() + " uses Rain of Arrows (area attack).");
        }
    }

    @Override
    public double calculateDamageReduction() {

        return Math.min(0.3, getStat(StatType.AGILITY) * 0.005);
    }
}
