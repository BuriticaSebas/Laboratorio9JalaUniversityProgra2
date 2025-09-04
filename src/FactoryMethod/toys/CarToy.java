package FactoryMethod.toys;

import FactoryMethod.ToyAbstract;

public class CarToy extends ToyAbstract {
    @Override
    public String play() {
      return "jugando con el carro";
    }
}
