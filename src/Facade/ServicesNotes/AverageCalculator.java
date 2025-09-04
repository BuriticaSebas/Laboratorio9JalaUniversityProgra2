package Facade.ServicesNotes;

import java.util.List;

public class AverageCalculator {

    public double average(List<Double> listaNotas){

        int totalNotes = listaNotas.size();
        double sumAllNotes = 0.0;
        for (double numero: listaNotas){
            System.out.println("el numero "+numero);
            sumAllNotes = sumAllNotes +  numero;
            System.out.println("la suma "+sumAllNotes);
        }

        return sumAllNotes / totalNotes;
    }
}
