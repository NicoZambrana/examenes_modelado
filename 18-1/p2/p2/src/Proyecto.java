import java.util.Enumeration;
import java.util.LinkedList;
import java.util.List;

public class Proyecto {
    private String nombre;
    private double bonus;
    private List<Cargo> empleados;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public Enumeration<Cargo> getEmpleados() {
        return java.util.Collections.enumeration(this.empleados);
    }
    void addEmpleado(Cargo c){
        this.empleados.add(c);
    }
    public Proyecto(String n, double b){
        this.setBonus(b);
        this.setNombre(n);
        this.empleados=new LinkedList<>();
    }

}
