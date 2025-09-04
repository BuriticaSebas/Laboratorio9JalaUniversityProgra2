package Singleton;

import java.util.HashMap;
import java.util.Map;

public class CodigoNacionalTransitoSingleton {

    private Map<Integer, String > reglas = new HashMap<>();
    private static CodigoNacionalTransitoSingleton instance = new CodigoNacionalTransitoSingleton();

    private CodigoNacionalTransitoSingleton(){
    }

    public void llenarReglas(){
        instance.reglas.put(1,"No pasar semaforo en rojo");
        instance.reglas.put(2,"llevar Casco");
        instance.reglas.put(3, "Ir muy rapido");
    }

    public static CodigoNacionalTransitoSingleton getInstance(){
        if (instance == null){
            instance = new CodigoNacionalTransitoSingleton() ;
        }
        return instance;
    }


    public Map<Integer, String> getReglas() {
        return reglas;
    }
}

