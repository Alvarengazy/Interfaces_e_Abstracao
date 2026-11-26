public abstract class Veiculo {
   String modelo;

   public Veiculo(String modelo){this.modelo = modelo;}

   public void ligar(){ System.out.println("Ligando Veiculo!");}
   public abstract void mover();
   public void desligar(){System.out.println("Desligando Veiculo");}

}
