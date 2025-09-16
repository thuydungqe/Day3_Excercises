package game.team;

import game.characters.GameCharacter;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private final String name;
    private final List<GameCharacter> members = new ArrayList<>();

    public Team(String name) {
        this.name = name;
    }

    public void add(GameCharacter c) { members.add(c); }
    public List<GameCharacter> getMembers() { return new ArrayList<>(members); }
    public boolean isDefeated() { return members.stream().noneMatch(GameCharacter::isAlive); }

    @Override
    public String toString() {
        return name + " members: " + members;
    }
}
