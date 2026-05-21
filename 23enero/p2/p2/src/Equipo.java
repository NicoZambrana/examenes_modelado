import java.util.*;
public class Equipo {
    private Estadio estadio;
    private List<Partido> locales, visitantes, partidosGanados;

    public Estadio getEstadio() {
        return estadio;
    }

    public void setEstadio(Estadio estadio) {
        assert estadio != null;
        this.estadio = estadio;
    }

    public Enumeration<Partido> getLocales() {
        return java.util.Collections.enumeration(locales);
    }

    public void addLocal(Partido p){
        assert  p != null;
        locales.add(p);
    }

    public Enumeration<Partido> getVisitantes() {
        return java.util.Collections.enumeration(visitantes);
    }
    public void addVisitante(Partido p){
        assert p != null;
        visitantes.add(p);
    }

    public Enumeration<Partido> getPartidosGanados() {
        return java.util.Collections.enumeration(partidosGanados);
    }
    public void addPartidoGanado(Partido p){
        assert  p!= null;
        partidosGanados.add(p);
    }

    public Equipo(Estadio e){
        assert e != null;
        this.setEstadio(e);
        e.addEquipo(this);
        locales = new LinkedList<>();
        visitantes = new LinkedList<>();
        partidosGanados = new LinkedList<>();
    }
}
