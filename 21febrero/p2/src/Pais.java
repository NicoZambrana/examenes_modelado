import java.util.*;

public class Pais {
    private List<Persona> habitante;

    public Enumeration<Persona> getHabitante() {
        return java.util.Collections.enumeration(habitante);
    }
    void addHabitante(Persona p){
        assert p != null;
        if(p.getPais()!=null) p.getPais().rmHabitante(p);
        habitante.add(p);
    }
    void rmHabitante(Persona p){
        assert p != null;
        habitante.remove(p);
    }

    public Pais(){
        habitante = new LinkedList<>();
    }


}
