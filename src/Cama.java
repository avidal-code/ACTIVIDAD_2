public class Cama {
    private String tamano;
    private String material;

    public Cama(String tamano, String material) {
        this.tamano = tamano;
        this.material = material;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }
}
