package Facade.ServicesNotes;

import java.util.ArrayList;
import java.util.List;

public class NotesRepository {
   private final List<Double> notes = new ArrayList<>();

   public NotesRepository(){
       notes.add(9.8);
       notes.add(5.9);
       notes.add(7.8);
       notes.add(5.3);
       notes.add(10.0);
   }
    public List<Double> getNotes() {
        return notes;
    }
}
