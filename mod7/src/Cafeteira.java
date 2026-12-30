public class Cafeteira {
    private String marca;
    private boolean ligada; // começa em false
    private int cafes;      // começa em 0

    public Cafeteira(String marca) {
        this.marca = marca;
    }

    public void ligar() {
        ligada = true;
        System.out.println(marca + " ligada!");
    }

    /**
     * Prepara cafés, mas só se a cafeteira estiver ligada.
     *
     * @param quantidade quantos cafés preparar
     */
    public void prepararCafe(int quantidade) {
        if (ligada) {
            cafes += quantidade;
            System.out.println("Preparando " + quantidade + " cafés...");
        } else {
            System.out.println("Ligue a cafeteira primeiro!");
        }
    }

    /**
     * Informa quantos cafés estão prontos.
     *
     * @return a quantidade de cafés
     */
    public int getCafes() {
        return cafes;
    }
}