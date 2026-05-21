public class Persona {
    private int fechaNacimiento;
    private Pais pais;
    private Relacion miembro1, miembro2;

    public Relacion getMiembro1() {
        return miembro1;
    }

    public void setMiembro1(Relacion miembro1) {
        assert(miembro1 == null || this.getMiembro2()==null);
        this.miembro1 = miembro1;
    }

    public Relacion getMiembro2() {
        return miembro2;
    }

    public void setMiembro2(Relacion miembro2) {
        assert (miembro2==null || this.getMiembro1()==null);
        this.miembro2 = miembro2;
    }


    public int getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(int fechaNacimiento) {
        assert fechaNacimiento >= 0;
        this.fechaNacimiento = fechaNacimiento;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        assert (!this.tienePareja() || pais == this.getPais());
        if(this.getPais()!=null) this.getPais().rmHabitante(this);
        pais.addHabitante(this);
        this.pais = pais;
    }



    public Persona(Pais p, int f){
        assert p != null;
        assert f >= 0;
        p.addHabitante(this);
        this.setPais(p);
        this.setFechaNacimiento(f);
    }

    public boolean tienePareja(){
        return (this.getMiembro1()!=null || this.getMiembro2()!=null);
    }
    public void mudarseA(Pais c){
        assert c != null;
        this.getPais().rmHabitante(this);
        c.addHabitante(this);
        this.setPais(c);
    }
    public Persona pareja(){
        if(this.getMiembro1()!=null) return this.getMiembro1().getMiembro2();
        if(this.getMiembro2()!=null) return this.getMiembro2().getMiembro1();
        return null;
    }
}
