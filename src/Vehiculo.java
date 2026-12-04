public abstract class Vehiculo {

    protected String matricula, marca;
    private int velocidadMaxima;

    public Vehiculo(String matricula, String marca, int velocidad) {
        this.matricula = matricula;
        this.marca = marca;
        this.velocidadMaxima = velocidad;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public void setVelocidadMaxima(int velocidad) {
        this.velocidadMaxima = velocidad;
    }

    public abstract int calcularConsumo();

    public void mostrarInformacion(){
        System.out.println("Marca: " + marca);
        System.out.println("Matricula: " + matricula);
        System.out.println("Velocidad máxima: " + velocidadMaxima);
    }
}
