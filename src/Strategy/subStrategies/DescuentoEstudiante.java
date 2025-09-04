package Strategy.subStrategies;

import Strategy.EstrategiaPrecio;

public class DescuentoEstudiante implements EstrategiaPrecio {
    @Override
    public double calcular(double precioBase) {
        return precioBase *0.90;
    }
}

