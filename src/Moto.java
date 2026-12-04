public class Moto  extends Vehiculo {
    private int cilindrad;

    public Moto(String matricula, String marca, int velocidadMaxima, int cilindrad) {
        super(matricula, marca, velocidadMaxima);
        this.cilindrad = cilindrad;
    }

    public int getCilindrad() {
        return cilindrad;
    }

    public void setCilindrad(int cilindrad) {
        this.cilindrad = cilindrad;
    }

    @Override
    public int calcularConsumo() {
        return getVelocidadMaxima() * 3;
    }
}
