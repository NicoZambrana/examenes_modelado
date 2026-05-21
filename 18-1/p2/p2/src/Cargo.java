public class Cargo {
    private Empleado empleado;
    private Proyecto proyecto;
    private Rol rol;
    public Empleado getEmpleado() {
        return empleado;
    }

    private void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public Proyecto getProyecto() {
        return proyecto;
    }

    private void setProyecto(Proyecto proyecto) {
        this.proyecto = proyecto;
    }

    public Rol getRol() {
        return rol;
    }

    private void setRol(Rol rol) {
        this.rol = rol;
    }

    public Cargo(Empleado e, Proyecto p, Rol r){
        assert e != null;
        assert p != null;
        assert r != null;
        this.setEmpleado(e);
        this.setRol(r);
        this.setProyecto(p);
        e.addProyecto(this);
        p.addEmpleado(this);
    }
}
