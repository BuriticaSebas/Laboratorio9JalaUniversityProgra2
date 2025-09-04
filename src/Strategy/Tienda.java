package Strategy;
public class Tienda {
    private EstrategiaPrecio estrategia;

    public Tienda(EstrategiaPrecio estrategia) {
        this.estrategia = estrategia;
    }

    public void setEstrategia(EstrategiaPrecio estrategia) {
        this.estrategia = estrategia;
    }

    public double precioFinal(double precioBase) {
        if (estrategia == null) throw new IllegalStateException("Estrategia no configurada");

        return estrategia.calcular(precioBase);
    }
}