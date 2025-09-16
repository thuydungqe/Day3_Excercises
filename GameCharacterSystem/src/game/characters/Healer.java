package game.characters;

public class Healer extends GameCharacter {
    public Healer(String name) {
        super(name, 85, 100);
        addStatPoint(StatType.INTELLIGENCE, 5);
        addStatPoint(StatType.VITALITY, 2);

        addAbility(new Ability("Heal", 12, 2, Ability.AbilityTarget.ALLY));
        addAbility(new Ability("Group Renew", 18, 5, Ability.AbilityTarget.ALLY));
    }

    @Override
    public void performBasicAttack(GameCharacter target) {
        int dmg = 3 + getStat(StatType.INTELLIGENCE)/2;
        target.receiveDamage(dmg);
        System.out.println(getName() + " strikes " + target.getName() + " for " + dmg);
    }

    @Override
    public void useAbility(Ability ability, GameCharacter target) {
        if (!getAbilities().contains(ability)) { System.out.println("Ability not known."); return; }
        if (!ability.isReady()) { System.out.println(ability.getName() + " is on cooldown."); return; }
        if (!spendMana(ability.getManaCost())) { System.out.println("Not enough mana."); return; }

        if ("Heal".equals(ability.getName())) {
            int healAmt = 20 + getStat(StatType.INTELLIGENCE);
            target.heal(healAmt);
            ability.use();
            System.out.println(getName() + " heals " + target.getName() + " for " + healAmt);
        } else if ("Group Renew".equals(ability.getName())) {
            // effect applied by combat engine to all allies
            ability.use();
            System.out.println(getName() + " uses Group Renew (heals allies over time).");
        }
    }

    @Override
    public double calculateDamageReduction() {
        return Math.min(0.2, getStat(StatType.VITALITY) * 0.01);
    }
}
