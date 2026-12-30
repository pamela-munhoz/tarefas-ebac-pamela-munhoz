public class Principal {
    public static void main(String[] args) {
        Cafeteira cafeteira = new Cafeteira("Mondial");
        cafeteira.prepararCafe(2); // ainda desligada
        cafeteira.ligar();
        cafeteira.prepararCafe(3);
        System.out.println("Cafés prontos: " + cafeteira.getCafes());
    }
}