package FactoryMethod.toys;

import FactoryMethod.ToyAbstract;

public enum ToysEnum {
    //Acá cada valor del Enum es una instancia y el metodo abstracto está siendo usado por esa instancia de Car
    CARS{
        @Override
        public ToyAbstract getInstance(){
            return new CarToy();
        }
    },
    DOLLS{
        @Override
        public ToyAbstract getInstance(){
            return new DollToy();
        }
    },
    BARBIES{
        @Override
        public ToyAbstract getInstance(){
            return new BarbieToys();
        }
    };
    
    public abstract ToyAbstract getInstance();
}
