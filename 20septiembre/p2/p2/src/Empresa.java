import java.util.*;
public class Empresa {
    private List<ContratoEnCurso> empleado;

    public Enumeration<ContratoEnCurso> getEmpleado(){
        return java.util.Collections.enumeration(empleado);
    }

    void addEmpleado(ContratoEnCurso c){
        empleado.add(c);
    }
     void rmEmpleado(ContratoEnCurso c){
        empleado.remove(c);
    }


}
