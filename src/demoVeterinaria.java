import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;

public class demoVeterinaria {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<PacienteMascota> listaPacientes = new ArrayList<>();

        int opcion;

        do {

            System.out.println("1. Ingresar paciente");
            System.out.println("2. Listar pacientes");
            System.out.println("3. Dias para vacuna");
            System.out.println("4. Actualizar nombre red");
            System.out.println("5. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.println("Nombre mascota:");
                    String nombre = sc.nextLine();

                    System.out.println("Nombre dueño:");
                    String dueno = sc.nextLine();

                    System.out.println("Peso ideal:");
                    int peso = sc.nextInt();

                    System.out.println("Especie (1 CANINO, 2 FELINO, 3 EXOTICO):");
                    int tipo = sc.nextInt();

                    Tipoespecie especie = null;
                    LocalDate fechaVacuna = null;

                    if (tipo == 1) {
                        especie = Tipoespecie.CANINO;
                        fechaVacuna = LocalDate.of(2026, 4, 15);
                    }

                    if (tipo == 2) {
                        especie = Tipoespecie.FELINO;
                        fechaVacuna = LocalDate.of(2026, 5, 10);
                    }

                    if (tipo == 3) {
                        especie = Tipoespecie.EXOTICO;
                        fechaVacuna = LocalDate.of(2026, 6, 5);
                    }

                    PacienteMascota paciente = new PacienteMascota(nombre, especie, peso, dueno, fechaVacuna);

                    listaPacientes.add(paciente);

                    break;

                case 2:

                    System.out.println("Lista de pacientes:");

                    for (PacienteMascota p : listaPacientes) {
                        System.out.println("Mascota registrada en la red: " + PacienteMascota.nombreRedVeterinaria);
                        p.diasParaVacuna();
                    }

                    break;

                case 3:

                    for (PacienteMascota p : listaPacientes) {
                        p.diasParaVacuna();
                    }

                    break;

                case 4:

                    PacienteMascota.actualizarNombreRed("Letirinaria");
                    System.out.println("Nombre de la red actualizado.");

                    break;

            }

        } while (opcion != 5);

    }
}



