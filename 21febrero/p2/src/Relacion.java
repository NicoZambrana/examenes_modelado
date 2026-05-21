public class Relacion {
    private Persona miembro1, miembro2;
    private int inicioRelacion;

    public int getInicioRelacion() {
        return inicioRelacion;
    }

    public void setInicioRelacion(int inicioRelacion) {
        this.inicioRelacion = inicioRelacion;
    }

    public Persona getMiembro1() {
        return miembro1;
    }

    public void setMiembro1(Persona miembro1) {
        this.miembro1 = miembro1;
    }

    public Persona getMiembro2() {
        return miembro2;
    }

    public void setMiembro2(Persona miembro2) {
        this.miembro2 = miembro2;
    }

    public Relacion(int i, Persona m1, Persona m2){
        assert m1 != m2;
        assert m1.getPais() == m2.getPais();
        assert (i >= m1.getFechaNacimiento()+18) && (i >= m2.getFechaNacimiento()+18);
        this.setInicioRelacion(i);
        this.setMiembro1(m1);
        this.setMiembro2(m2);
        m1.setMiembro1(this);
        m2.setMiembro2(this);
    }
    public void rmRelacion(){
        miembro1.setMiembro1(null);
        miembro2.setMiembro2(null);
        this.setMiembro1(null);
        this.setMiembro2(null);
    }
}
