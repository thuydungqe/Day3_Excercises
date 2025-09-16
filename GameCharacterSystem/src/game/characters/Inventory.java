package game.characters;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Inventory {
    private final List<Item> items = new ArrayList<>();
    private final int capacity;

    public Inventory(int capacity) {
        this.capacity = capacity;
    }

    public boolean add(Item item) {
        if (items.size() >= capacity) return false;
        items.add(item);
        return true;
    }

    public boolean remove(Item item) {
        return items.remove(item);
    }

    public Optional<Item> findById(String id) {
        return items.stream().filter(i -> i.getId().equals(id)).findFirst();
    }

    public List<Item> listAll() {
        return new ArrayList<>(items);
    }
}
