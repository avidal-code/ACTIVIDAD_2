public class Habitacion {
    private Cama miCama;
    private Armario miArmario;
    private Escritorio miEscritorio;

    public Habitacion(Cama miCama, Armario miArmario, Escritorio miEscritorio) {
        this.miCama = miCama;
        this.miArmario = miArmario;
        this.miEscritorio = miEscritorio;
    }

    public Cama getMiCama() {
        return miCama;
    }

    public void setMiCama(Cama miCama) {
        this.miCama = miCama;
    }

    public Armario getMiArmario() {
        return miArmario;
    }

    public void setMiArmario(Armario miArmario) {
        this.miArmario = miArmario;
    }

    public Escritorio getMiEscritorio() {
        return miEscritorio;
    }

    public void setMiEscritorio(Escritorio miEscritorio) {
        this.miEscritorio = miEscritorio;
    }

    public void verHabitacion() {
        System.out.println("Habitacion equipada con:");
        System.out.println("- Cama: tamano " + miCama.getTamano() + ", material " + miCama.getMaterial());
        System.out.println("- Armario: " + miArmario.getNumeroPuertas() + " puertas, color " + miArmario.getColor());
        System.out.println("- Escritorio: largo " + miEscritorio.getLargo() + " cm, tiene cajones " + miEscritorio.isTieneCajones());
    }
}
