public class Escritorio {
    private int largo;
    private boolean tieneCajones;

    public Escritorio(int largo, boolean tieneCajones) {
        this.largo = largo;
        this.tieneCajones = tieneCajones;
    }

    public int getLargo() {
        return largo;
    }

    public void setLargo(int largo) {
        this.largo = largo;
    }

    public boolean isTieneCajones() {
        return tieneCajones;
    }

    public void setTieneCajones(boolean tieneCajones) {
        this.tieneCajones = tieneCajones;
    }
}
