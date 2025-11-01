package terceiraAula;

public class Carro {
    private int bancos;
    private String motor;
    private String gps;
    private String compBordo;

    public Carro() {
    }
    
    public void setBancos(int bancos) {
        this.bancos = bancos;
    }

    public void setMotor(String motor) {
        this.motor = motor;
    }

    public void setGPS(String gps) {
        this.gps = gps;
    }

    public void setCompBordo(String compBordo) {
        this.compBordo = compBordo;
    }

    @Override
    public String toString() {
        return "Carro [bancos=" + bancos + ", motor=" + motor + ", gps=" + 
               (gps != null ? gps : "Nenhum") + ", compBordo=" + 
               (compBordo != null ? compBordo : "Nenhum") + "]";
    }
}