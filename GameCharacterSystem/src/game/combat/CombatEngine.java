package game.combat;

import game.characters.*;

import java.util.*;
import java.util.stream.Collectors;


public class CombatEngine {

    public static void runCombat(List<GameCharacter> teamA, List<GameCharacter> teamB, int maxRounds) {
        System.out.println("Combat start!");
        List<GameCharacter> all = new ArrayList<>();
        all.addAll(teamA);
        all.addAll(teamB);

        for (int round = 1; round <= maxRounds; round++) {
            System.out.println("\n--- Round " + round + " ---");

            all.sort(Comparator.comparingInt(c -> -c.getStat(game.characters.StatType.AGILITY)));

            for (GameCharacter c : new ArrayList<>(all)) {
                if (!c.isAlive()) continue;

                List<GameCharacter> enemies = teamA.contains(c) ? alive(teamB) : alive(teamA);
                List<GameCharacter> allies = teamA.contains(c) ? alive(teamA) : alive(teamB);

                if (enemies.isEmpty()) {
                    System.out.println("All enemies defeated. " + (teamA.contains(c) ? "Team A" : "Team B") + " wins!");
                    return;
                }


                boolean acted = false;
                if (c instanceof game.characters.Healer) {
                    GameCharacter lowAlly = allies.stream().filter(GameCharacter::isAlive).min(Comparator.comparingInt(GameCharacter::getHealth)).orElse(null);
                    if (lowAlly != null && lowAlly.getHealth() < lowAlly.getMaxHealth() * 0.6) {
                        Ability heal = findAbilityByName(c, "Heal");
                        if (heal != null && heal.isReady() && c.getMana() >= heal.getManaCost()) {
                            c.useAbility(heal, lowAlly);
                            acted = true;
                        }
                    }
                }

                if (!acted) {

                    Optional<Ability> dmgAbility = c.getAbilities().stream()
                            .filter(a -> a.getTargetType() == Ability.AbilityTarget.ENEMY && a.isReady() && c.getMana() >= a.getManaCost())
                            .findFirst();
                    if (dmgAbility.isPresent()) {
                        GameCharacter target = enemies.get(0);
                        c.useAbility(dmgAbility.get(), target);
                        acted = true;
                    }
                }

                if (!acted) {

                    GameCharacter target = enemies.get(0);
                    c.performBasicAttack(target);
                }


                c.tickTurn();


                teamA.removeIf(x -> !x.isAlive());
                teamB.removeIf(x -> !x.isAlive());
            }


            if (alive(teamA).isEmpty()) {
                System.out.println("Team B wins!");
                return;
            } else if (alive(teamB).isEmpty()) {
                System.out.println("Team A wins!");
                return;
            }
        }
        System.out.println("Max rounds reached, draw.");
    }

    private static List<GameCharacter> alive(List<GameCharacter> list) {
        return list.stream().filter(GameCharacter::isAlive).collect(Collectors.toList());
    }

    private static Ability findAbilityByName(GameCharacter c, String name) {
        return c.getAbilities().stream().filter(a -> a.getName().equals(name)).findFirst().orElse(null);
    }



}
