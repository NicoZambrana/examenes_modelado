import java.util.Collection;
import java.util.Enumeration;
import java.util.LinkedList;
import java.util.List;

public class Empleado {
    private String nombre;
    private String titulacion;
    private List<Cargo> proyectos;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTitulacion() {
        return titulacion;
    }

    public void setTitulacion(String titulacion) {
        this.titulacion = titulacion;
    }

    public Enumeration<Cargo> getProyectos() {
        return java.util.Collections.enumeration(proyectos);
    }
    void addProyecto(Cargo c){
        this.proyectos.add(c);
    }

    public Empleado(String n, String t){
        this.setNombre(n);
        this.setTitulacion(t);
        this.proyectos = new LinkedList<>();
    }
}
