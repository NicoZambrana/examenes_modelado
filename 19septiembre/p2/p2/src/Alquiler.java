public class Alquiler {

    private Vehiculo vehiculo;
    private Persona persona;

    private int inicio;
     private int fin;

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public int getInicio() {
        return inicio;
    }

    public void setInicio(int inicio) {
        this.inicio = inicio;
    }

    public int getFin() {
        return fin;
    }

    public void setFin(int fin) {
        this.fin = fin;
    }

    public Alquiler(Persona p, Vehiculo v, int i){
        assert p != null;
        assert v != null;
        assert i >= 0;
        this.setInicio(i);
        this.setPersona(p);
        this.setVehiculo(v);
        p.addAlquiler(this);
        //añadir alquileres a persona y vehiculo

    }

    public void Finalizar(int f){
        assert f > this.getInicio();
        this.setFin(f);
    }
}
