package FactoryMethod.toys;

import FactoryMethod.ToyAbstract;

public class BarbieToys extends ToyAbstract {
    @Override
    public String play() {
        return "Jugando con Barbies";
    }
}
