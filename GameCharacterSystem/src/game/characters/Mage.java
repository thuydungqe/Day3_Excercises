package game.characters;

public class Mage extends GameCharacter {
    public Mage(String name) {
        super(name, 70, 120);
        addStatPoint(StatType.INTELLIGENCE, 7);
        addStatPoint(StatType.VITALITY, 1);

        addAbility(new Ability("Fireball", 15, 2, Ability.AbilityTarget.ENEMY));
        addAbility(new Ability("Mana Shield", 10, 5, Ability.AbilityTarget.SELF));
    }

    @Override
    public void performBasicAttack(GameCharacter target) {
        int dmg = 4 + getStat(StatType.INTELLIGENCE) / 2;
        target.receiveDamage(dmg);
        System.out.println(getName() + " casts weak bolt on " + target.getName() + " for " + dmg);
    }

    @Override
    public void useAbility(Ability ability, GameCharacter target) {
        if (!getAbilities().contains(ability)) { System.out.println("Ability not known."); return; }
        if (!ability.isReady()) { System.out.println(ability.getName() + " is on cooldown."); return; }
        if (!spendMana(ability.getManaCost())) { System.out.println("Not enough mana."); return; }

        if ("Fireball".equals(ability.getName())) {
            int dmg = 20 + getStat(StatType.INTELLIGENCE);
            target.receiveDamage(dmg);
            target.addStatus(new StatusEffect("Burn", 3, false, -2)); // DOT -2 HP/turn
            ability.use();
            System.out.println(getName() + " launches Fireball at " + target.getName() + " for " + dmg);
        } else if ("Mana Shield".equals(ability.getName())) {
            addStatus(new StatusEffect("Mana Shield", 2, true, 0));
            ability.use();
            System.out.println(getName() + " raises a Mana Shield (reduces incoming damage) for 2 turns.");
        }
    }

    @Override
    public double calculateDamageReduction() {

        double shield = getActiveEffects().stream().anyMatch(s -> s.getName().equals("Mana Shield")) ? 0.25 : 0.0;
        return shield;
    }


}
