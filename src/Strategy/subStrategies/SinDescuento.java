package Strategy.subStrategies;

import Strategy.EstrategiaPrecio;

public class SinDescuento implements EstrategiaPrecio {
    @Override
    public double calcular(double precioBase ) {
        return precioBase ;
    }
}