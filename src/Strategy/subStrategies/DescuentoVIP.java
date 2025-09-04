package Strategy.subStrategies;

import Strategy.EstrategiaPrecio;

public class DescuentoVIP implements EstrategiaPrecio {
    @Override
    public double calcular(double precioBase) {
        return precioBase *0.80;
    }
}

