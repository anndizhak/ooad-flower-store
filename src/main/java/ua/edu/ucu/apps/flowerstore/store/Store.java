package ua.edu.ucu.apps.flowerstore.store;

import java.util.List;
import java.util.ArrayList;
import ua.edu.ucu.apps.flowerstore.flower.Flower;

public class Store {
    private final List<Flower> flowers = new ArrayList<>();

    public void add(Flower flower) {
        if (flower == null) {
            throw new IllegalArgumentException("Flower cannot be null");
        }
        flowers.add(flower);
    }

    public List<Flower> search(FlowerSpec spec) {
        List<Flower> result = new ArrayList<>();
        for (Flower flower : flowers) {
            if (spec.matches(flower)) {
                result.add(flower);
            }
        }
        return result;
    }
}
