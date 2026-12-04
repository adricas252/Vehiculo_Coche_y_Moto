public class Coche extends Vehiculo{
    private int numeroPuertas;

    public Coche(String matricula, String marca, int velocidadMaxima, int numeroPuertas) {
        super(matricula, marca, velocidadMaxima);
        this.numeroPuertas = numeroPuertas;
    }

    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    public void setNumeroPuertas(int numeroPuertas) {
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public int calcularConsumo() {
        return super.getVelocidadMaxima() * numeroPuertas;
    }
}
