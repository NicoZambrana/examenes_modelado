public class VehiculoTerrestre extends Vehiculo{
    private int numRuedas;

    public int getNumRuedas() {
        return numRuedas;
    }

    public void setNumRuedas(int numRuedas) {
        this.numRuedas = numRuedas;
    }

    public VehiculoTerrestre(int nR){
        assert nR > 0;
        this.setMaxVelocidad(30.0);
        this.setDelta(5.0);
        this.setEntorno(Entorno.tierra);
        numRuedas=nR;
    }
    @Override
    public void avanzar(int segundos) {
        assert segundos>0;
        if(this.getEntorno()!=Entorno.tierra){
            this.setVelocidad(0.0);
        }else{
            this.setPosicion(segundos*this.getVelocidad());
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
