public class VehiculoMarino extends Vehiculo{
    private boolean sonar;

    public boolean isSonar() {
        return sonar;
    }

    public void setSonar(boolean sonar) {
        this.sonar = sonar;
    }
    public VehiculoMarino(){
        this.setSonar(true);
        this.setMaxVelocidad(10.0);
        this.setDelta(2.0);
        this.setEntorno(Entorno.agua);
    }

    @Override
    public void avanzar(int segundos) {
        assert segundos > 0;
        if(this.getEntorno()!=Entorno.agua){
            this.setVelocidad(0.0);
        }else{
            this.setVelocidad(this.getVelocidad()*segundos);
        }
    }

    @Override
    public void aumentarVelocidad() {
        if(this.getVelocidad()+this.getDelta()>=this.getMaxVelocidad()){
            this.setVelocidad(this.getMaxVelocidad());
        }else{
            this.setVelocidad(this.getVelocidad()+this.getDelta());
        }
    }

    @Override
    public void disminuirVelocidad() {
        if(this.getVelocidad()-this.getDelta()<=0.0){
            this.setVelocidad(0.0);
        }else{
            this.setVelocidad(this.getVelocidad()-this.getDelta());
        }
    }
}
