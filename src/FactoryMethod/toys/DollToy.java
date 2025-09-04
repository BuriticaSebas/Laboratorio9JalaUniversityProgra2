package FactoryMethod.toys;

import FactoryMethod.ToyAbstract;

public class DollToy extends ToyAbstract {
    @Override
    public String play() {
        return "Jugando con muñecas";
    }
}
