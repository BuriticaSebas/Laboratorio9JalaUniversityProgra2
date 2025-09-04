package Facade;

import Facade.ServicesNotes.AverageCalculator;
import Facade.ServicesNotes.NotesRepository;

public class GenerateNotesReportFacade {
    public void generateReport(){
        NotesRepository notesRepository = new NotesRepository();
        AverageCalculator averageCalculator = new AverageCalculator();
       double notes =  averageCalculator.average(notesRepository.getNotes());
        System.out.println("El promedio de las notas es: " + notes);
    }

}
