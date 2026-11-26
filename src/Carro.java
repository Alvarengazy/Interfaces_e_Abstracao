public class Carro extends Veiculo implements Rastreavel{
    
    public Carro(String modelo){ super(modelo);}

    @Override 
    public void ligar(){ System.out.println("Carro Ligado");}

    @Override 
    public void desligar(){System.out.println("Carro Desligado");}

    @Override 
    public void mover(){System.out.println("O carro está andando.");}

    @Override 
    public void rastrear(){ System.out.println("Rastreando o Carro...");}
}
