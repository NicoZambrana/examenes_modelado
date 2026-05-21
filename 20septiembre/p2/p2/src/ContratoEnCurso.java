import java.util.*;
public class ContratoEnCurso {
    private Empleado empleado;
    private Empresa empresa;
    private int salario;
    private int comienzo;
    private boolean aTiempoCompleto;
     Empleado getEmpleado() {
        return empleado;
    }

     void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

     Empresa getEmpresa() {
        return empresa;
    }

     void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

     int getSalario() {
        return salario;
    }

     void setSalario(int salario) {
        this.salario = salario;
    }

     int getComienzo() {
        return comienzo;
    }

     void setComienzo(int comienzo) {
        this.comienzo = comienzo;
    }

     boolean isaTiempoCompleto() {
        return aTiempoCompleto;
    }

     void setaTiempoCompleto(boolean aTiempoCompleto) {
        this.aTiempoCompleto = aTiempoCompleto;
    }
    public ContratoEnCurso(Empresa empr, Empleado empl, int s, int c, boolean t){
         assert empr!= null;
         assert empl != null;
         assert !t || !empl.tieneContratoTiempoCompleto();
         assert s >=0;
         assert  c >= 0;
         this.setComienzo(c);
         this.setEmpleado(empl);
         this.setEmpresa(empr);
         this.setSalario(s);
         this.setaTiempoCompleto(t);
         empr.addEmpleado(this);
         empl.addEmpresa(this);

    }
}
