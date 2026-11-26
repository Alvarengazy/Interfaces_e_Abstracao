public class Main {

    public static void main(String[] args) {
        
        Moto moto = new Moto("Honda CG 160"); System.out.println("Modelo: " + moto.modelo);
        Carro carro = new Carro("Toyota Corolla");
        Notebook note = new Notebook();
        Celular celular = new Celular();
        Rastreavel primeiro = new Carro("Honda");

        moto.ligar();
        moto.mover();
        moto.desligar();
        moto.rastrear();

        note.rastrear();

        primeiro.rastrear();

        
    }
}