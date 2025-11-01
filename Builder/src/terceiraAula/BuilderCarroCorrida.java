package terceiraAula;

public class BuilderCarroCorrida implements Builder {
    private Carro carro;

    public BuilderCarroCorrida() {
        this.reset();
    }

    @Override
    public void reset() {
        this.carro = new Carro();
    }

    @Override
    public void setMotor(String motor) {
        this.carro.setMotor(motor);
    }

    @Override
    public void setGPS(String gps) {
        this.carro.setGPS(gps);
    }

    @Override
    public void setCompBordo(String cb) {
        this.carro.setCompBordo(cb);
    }

    @Override
    public void setBancos(int bancos) {
        this.carro.setBancos(bancos);
    }

    @Override
    public Carro getResult() {
        Carro produto = this.carro;
        this.reset(); 
        return produto;
    }
}