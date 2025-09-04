package FactoryMethod;

import FactoryMethod.toys.ToysEnum;

public class ToyFactory {
    public ToyAbstract getTypeToy(String typeToy){
        if (typeToy == null){
            return null;
        }
        try {

            ToysEnum factoryToys = ToysEnum.valueOf(typeToy.toUpperCase());
            return factoryToys.getInstance();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    };

}
