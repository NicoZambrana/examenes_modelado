import java.util.*;
public class Empleado {
    private List<ContratoEnCurso> empresa = new LinkedList<>();

    public Enumeration<ContratoEnCurso> getEmpresa(){
        return java.util.Collections.enumeration(empresa);
    }

     void addEmpresa(ContratoEnCurso c){
        empresa.add(c);
    }
     void rmEmpresa(ContratoEnCurso c){
        empresa.remove(c);
    }
    boolean tieneContratoTiempoCompleto(){
        Enumeration<ContratoEnCurso> contratos = this.getEmpresa();
        while(contratos.hasMoreElements()){
             if (contratos.nextElement().isaTiempoCompleto())  return true;
        }
        return false;
    }

}
