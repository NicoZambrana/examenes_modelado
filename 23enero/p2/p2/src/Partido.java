import java.util.*;
public class Partido {
    private Equipo local, visitante, ganador;

    private boolean jugado = false;
    private int golesLocal = 0;
    private int golesVisitante = 0;

    public Equipo getLocal() {
        return local;
    }

    public void setLocal(Equipo local) {
        this.local = local;
    }

    public Equipo getVisitante() {
        return visitante;
    }

    public void setVisitante(Equipo visitante) {
        this.visitante = visitante;
    }



    public boolean isJugado() {
        return jugado;
    }

    public void setJugado() {
        assert !this.isJugado();
        this.jugado=true;
        if(this.getGolesLocal()>this.getGolesVisitante()){
            this.ganador=this.getLocal();
            this.getLocal().addPartidoGanado(this);
        }
        if(this.getGolesVisitante()>this.getGolesLocal()){
            this.ganador=this.getVisitante();
            this.getVisitante().addPartidoGanado(this);
        }
    }

    public int getGolesLocal() {
        return golesLocal;
    }

    public void setGolesLocal(int golesLocal) {
        assert golesLocal>=0;
        this.golesLocal = golesLocal;
    }

    public int getGolesVisitante() {
        return golesVisitante;
    }

    public void setGolesVisitante(int golesVisitante) {
        assert golesVisitante >= 0;
        this.golesVisitante = golesVisitante;
    }
    public Partido(Equipo l, Equipo v){
        assert l != null;
        assert v != null;
        assert l != v;
        this.setLocal(l);
        l.addLocal(this);
        this.setVisitante(v);
        v.addVisitante(this);
    }

    public void golLocal(){
        this.setGolesLocal(this.getGolesLocal()+1);
    }

    public void golVisitante(){
        this.setGolesVisitante(this.getGolesVisitante()+1);
    }
}
