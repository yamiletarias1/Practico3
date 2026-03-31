import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public class PacienteMascota {
public static void main (String[] args){}
    private String nombreMascota;
    private Tipoespecie especie;
    private int pesoIdeal;
    private String nombreDueno;
    private LocalDate fechaProximaVacuna;

    public static String nombreRedVeterinaria = "VetPlus";

    public PacienteMascota(String nombreMascota, Tipoespecie especie, int pesoIdeal,
                           String nombreDueño, LocalDate fechaProximaVacuna) {

        this.nombreMascota = nombreMascota;
        this.especie = especie;
        this.pesoIdeal = pesoIdeal;
        this.nombreDueno = nombreDueño;
        this.fechaProximaVacuna = fechaProximaVacuna;
    }

    public void diasParaVacuna() {

        LocalDate hoy = LocalDate.now();
        long dias = ChronoUnit.DAYS.between(hoy, fechaProximaVacuna);

        System.out.println("La mascota " + nombreMascota +
                " le faltan " + dias + " dias para su vacuna");
    }

    public static void actualizarNombreRed(String nuevoNombre) {
        nombreRedVeterinaria = nuevoNombre;
    }
}
