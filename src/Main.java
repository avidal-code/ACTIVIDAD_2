public class Main {
    public static void main(String[] args) {
        Cama cama = new Cama("Matrimonio", "Madera");
        Armario armario = new Armario(3, "Blanco");
        Escritorio escritorio = new Escritorio(120, true);

        Habitacion miCuarto = new Habitacion(cama, armario, escritorio);

        miCuarto.verHabitacion();

        System.out.println(miCuarto.getMiEscritorio().isTieneCajones());
    }
}
