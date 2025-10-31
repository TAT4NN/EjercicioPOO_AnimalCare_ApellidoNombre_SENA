package veterinaria;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)){


            System.out.println("Ingrese el nombre del veterinario: ");
            String nombreV = sc.nextLine();


            System.out.println("Ingrese la identificacion del veterinario: ");
            String identificacionV = sc.nextLine();

            System.out.println("Ingrese la edad del veterinario: ");
            int edadV =Integer.parseInt(sc.nextLine());

            System.out.println("Ingrese la especialidad del veterinario: ");
            String especialidadV = sc.nextLine();

            System.out.println("Ingrese el nombre de la mascota: ");
            String nombreMascota = sc.nextLine();

            System.out.println("Ingrese el salario base del veterinario: ");
            double salarioBaseV = Double.parseDouble(sc.nextLine());

            Veterinario Vet = new Veterinario(nombreV,identificacionV,edadV, especialidadV,salarioBaseV, nombreMascota);

            System.out.println("Ingrese el nombre del asistente:");
            String nombreAs = sc.nextLine();

            System.out.println("Ingrese la identificacion del asistente:");
            String idAs = sc.nextLine();

            System.out.println("Ingrese la edad del asistente:");
            int edadAs = Integer.parseInt(sc.nextLine());

            System.out.println("Ingrese los turnos trabajados del asistente:");
            int turnosTrabajados = Integer.parseInt(sc.nextLine());

            System.out.println("Ingrese el pago por turno del asistente:");
            double pagoPorTurno = Double.parseDouble(sc.nextLine());

            Asistente As = new Asistente(nombreAs,idAs,edadAs,turnosTrabajados,pagoPorTurno);

            System.out.println("Ingrese el nombre del pasante:");
            String nombrePa = sc.nextLine();

            System.out.println("Ingrese la identificacion del pasante:");
            String idPa = sc.nextLine();

            System.out.println("Ingrese la edad del pasante:");
            int edadPa = Integer.parseInt(sc.nextLine());

            System.out.println("Ingrese las horas de practica del pasante:");
            int horasDePractica = Integer.parseInt(sc.nextLine());

            Pasante pa = new Pasante(nombrePa,idPa,edadPa,horasDePractica);

            System.out.println(Vet.toString());
            System.out.println(As.toString());
            System.out.println(pa.toString());

            Persona[] personas = new Persona[] {Vet,As,pa};
            for(Persona p : personas){
                System.out.println(p.describir());
            }
        }


    }
}
