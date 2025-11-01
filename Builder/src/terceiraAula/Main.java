package terceiraAula;

public class Main {
    public static void main(String[] args) {
        Diretor diretor = new Diretor();

        // 1. Criando um Carro Normal
        BuilderCarroNormal normalBuilder = new BuilderCarroNormal();
        diretor.makeCarroNormal(normalBuilder); 
        Carro carroNormal = normalBuilder.getResult();
        System.out.println("Carro Normal (BuilderCarroNormal):\n" + carroNormal);

        System.out.println("\n--------------------------\n");

        // 2. Criando um Carro SUV
        BuilderCarroSUV suvBuilder = new BuilderCarroSUV();
        diretor.makeCarroSUV(suvBuilder);
        Carro carroSUV = suvBuilder.getResult();
        System.out.println("Carro SUV (BuilderCarroSUV):\n" + carroSUV);

        System.out.println("\n--------------------------\n");

        // 3. Criando uma Camionete (BuilderCamionete)
        BuilderCamionete camioneteBuilder = new BuilderCamionete();
        diretor.makeCarroLongo(camioneteBuilder);
        Carro camionete = camioneteBuilder.getResult();
        System.out.println("Camionete (BuilderCamionete):\n" + camionete);

        System.out.println("\n--------------------------\n");

        // 4. Criando um Carro de Corrida (BuilderCarroCorrida) de forma customizada
        BuilderCarroCorrida corridaBuilder = new BuilderCarroCorrida();
        corridaBuilder.reset();
        corridaBuilder.setMotor("V10 High Performance");
        corridaBuilder.setBancos(2);
        corridaBuilder.setCompBordo("Telemetria Pro");
        Carro carroCorrida = corridaBuilder.getResult();
        System.out.println("Carro de Corrida (Customizado):\n" + carroCorrida);
    }
}