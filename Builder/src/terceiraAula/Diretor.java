package terceiraAula;

public class Diretor {
    
    // Constrói um carro normal
    public void makeCarroNormal(Builder builder) {
        builder.reset();
        builder.setBancos(4);
        builder.setMotor("1.0");
    }

    // Constrói um Carro SUV
    public void makeCarroSUV(Builder builder) {
        builder.reset();
        builder.setBancos(4);
        builder.setMotor("1.8"); 
        builder.setGPS("GPS X");
        builder.setCompBordo("CB X");
    }

    // Constrói um Carro Esportivo (adaptado do diagrama)
    public void makeCarroEsportivo(Builder builder) {
        builder.reset();
        builder.setMotor("2.5 Turbo");
        builder.setBancos(2);
        builder.setGPS("Sport GPS");
    }
    
    // Constrói um Carro Longo/Camionete (adaptado do diagrama)
    public void makeCarroLongo(Builder builder) {
        builder.reset();
        builder.setBancos(7);
        builder.setMotor("2.0 Diesel");
        builder.setCompBordo("Entretenimento");
    }
}