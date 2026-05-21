import java.util.*;
public class Estadio {
    private List<Equipo> equipo;

    public Enumeration<Equipo> getEquipo() {
        return java.util.Collections.enumeration(equipo);
    }

    public void addEquipo(Equipo e){
        assert e != null;
        equipo.add(e);
    }

    public Estadio(){
        equipo = new LinkedList<>();
    }
}
