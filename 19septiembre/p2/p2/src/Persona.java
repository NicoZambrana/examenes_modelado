import java.util.Enumeration;
import java.util.LinkedList;
import java.util.*;

public class Persona {
    private List<Alquiler>  vehiculo;

    public Persona(){
        vehiculo = new LinkedList<>();
    }

    public void addAlquiler(Alquiler a){
        if(this.vehiculo.size()>=1){
            Alquiler ultimo = this.vehiculo.get(this.vehiculo.size()-1);
            if(ultimo.getFin()==-1) return;
            if(ultimo.getFin()> a.getInicio())return;
        }
        this.vehiculo.add(a);
    }

    public Enumeration<Vehiculo> getAlquileres(){
        return java.util.Collection(this.vehiculo);
    }
}
