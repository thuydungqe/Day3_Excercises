package game.app;

import game.characters.*;
import game.combat.CombatEngine;

import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Warrior w = new Warrior("Thor");
        Mage m = new Mage("Gandalf");
        Archer a = new Archer("Legolas");
        Healer h = new Healer("Sister Mercy");

        Item sword = new Item("w1", "Iron Sword", "A sharp blade");
        Item robe = new Item("a1", "Mystic Robe", "Increases mana regen");
        w.getInventory().add(sword);
        m.setEquipment(new Equipment(null, robe));


        List<GameCharacter> teamA = new ArrayList<>();
        teamA.add(w);
        teamA.add(h);

        List<GameCharacter> teamB = new ArrayList<>();
        teamB.add(m);
        teamB.add(a);


        System.out.println("Team A: " + teamA);
        System.out.println("Team B: " + teamB);


        CombatEngine.runCombat(teamA, teamB, 20);
    }
}
