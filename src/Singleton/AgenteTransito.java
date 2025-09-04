package Singleton;

import java.util.Map;

public class AgenteTransito {
    public String nombre;

    public AgenteTransito(String nombre){
       this.nombre = nombre;
    }

    public boolean buscarMulta(int razon){

        Map<Integer, String> reglas =  CodigoNacionalTransitoSingleton.getInstance().getReglas();

       return reglas.containsKey(razon);
    };

    public void multar(String razon){
        new Multa(razon);
    }
}
