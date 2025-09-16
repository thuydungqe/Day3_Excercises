package game.characters;

public class Warrior extends GameCharacter {

    public Warrior(String name) {
        super(name, 120, 30);

        addStatPoint(StatType.STRENGTH, 5);
        addStatPoint(StatType.VITALITY, 3);


        addAbility(new Ability("Shield Slam", 5, 3, Ability.AbilityTarget.ENEMY));
        addAbility(new Ability("Battle Cry", 0, 5, Ability.AbilityTarget.SELF));
    }

    @Override
    public void performBasicAttack(GameCharacter target) {
        int damage = 8 + getStat(StatType.STRENGTH);
        target.receiveDamage(damage);
        System.out.println(getName() + " hits " + target.getName() + " for " + damage + " damage.");
    }

    @Override
    public void useAbility(Ability ability, GameCharacter target) {
        if (!getAbilities().contains(ability)) {
            System.out.println("Ability not known.");
            return;
        }
        if (!ability.isReady()) {
            System.out.println(ability.getName() + " is on cooldown.");
            return;
        }
        if (!spendMana(ability.getManaCost())) {
            System.out.println("Not enough mana.");
            return;
        }
        if ("Shield Slam".equals(ability.getName())) {
            int dmg = 12 + getStat(StatType.STRENGTH);
            target.receiveDamage(dmg);
            ability.use();

            target.addStatus(new StatusEffect("Slammed", 1, false, 0));
            System.out.println(getName() + " uses Shield Slam on " + target.getName() + " for " + dmg + " damage.");
        } else if ("Battle Cry".equals(ability.getName())) {
            addStatus(new StatusEffect("Battle Cry Buff", 2, true, 0));
            ability.use();
            System.out.println(getName() + " uses Battle Cry and gains buff for 2 turns.");
        }
    }

    @Override
    public double calculateDamageReduction() {

        return Math.min(0.5, getStat(StatType.VITALITY) * 0.01);
    }
}
