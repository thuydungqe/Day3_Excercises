package game.characters;

public class Equipment {
    private Item weapon;
    private Item armor;

    public Equipment(Item weapon, Item armor) {
        this.weapon = weapon;
        this.armor = armor;
    }

    public Item getWeapon() { return weapon; }
    public Item getArmor() { return armor; }

    public void equipWeapon(Item w) { this.weapon = w; }
    public void equipArmor(Item a) { this.armor = a; }
}
