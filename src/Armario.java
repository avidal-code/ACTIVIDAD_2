public class Armario {
    private int numeroPuertas;
    private String color;

    public Armario(int numeroPuertas, String color) {
        this.numeroPuertas = numeroPuertas;
        this.color = color;
    }

    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    public void setNumeroPuertas(int numeroPuertas) {
        this.numeroPuertas = numeroPuertas;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
