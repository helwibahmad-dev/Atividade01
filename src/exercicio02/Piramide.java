package exercicio02;

public class Piramede {
    private double base;
    private double altura;

    public Piramede(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
    public double calcularVolume() {
        return (1.0 / 3.0) * base * altura;
    }

    public void exibirDados() {
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        System.out.printf("Volume da pirâmide: %.2f\n", calcularVolume());
    }
}
