public class Moto extends Veiculo implements Rastreavel{


    public Moto(String modelo){
        super(modelo);
    }

    @Override
    public void mover(){System.out.println("A moto está se movendo!!");}

    @Override 
    public void ligar(){System.out.println("Ligando a Moto!!!");}

    @Override
    public void desligar(){System.out.println("Desligando a Moto!!");}

    @Override 
    public void rastrear(){System.out.println("Rastreando moto....");}


}
