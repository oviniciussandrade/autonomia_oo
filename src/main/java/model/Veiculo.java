package model;

public class Veiculo {

    private double distancia;
    private double litros;

    public Veiculo() {
    }

    public Veiculo(double distancia, double litros) {
        this.distancia = distancia;
        this.litros = litros;
    }

    public double getDistancia() {
        return distancia;
    }

    public double getLitros() {
        return litros;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public void setLitros(double litros) {
        this.litros = litros;

    }

    public double getConsumo() {
        return (distancia / litros);
    }
}
