package veterinaria;

public class Veterinario extends Persona {

    private String especialidadV;
    private double salarioBase;
    private String nombreMascota;

    public String getNombreMascota() {
        return nombreMascota;
    }

    public void setNombreMascota(String nombreMascota) {
        this.nombreMascota = nombreMascota;
    }

    public Veterinario(String nombreV, String identificacionV, int edadV, String especialidadV, double salarioBaseV, String nombreMascota) {
        super(nombreV, identificacionV, edadV);
        this.especialidadV = especialidadV;
        this.salarioBase = salarioBaseV;
    }


    public java.lang.String describir() {
        return "Soy un veterinario especializado en " + especialidadV
                +"\n" + atenderMascota(nombreMascota);
    }

    @Override
    public double calcularPago() {
        return salarioBase * 1.10;
    }

    public String atenderMascota(String nombreMascota) {
        return "El veterinario atendió a:" + nombreMascota;
    }


    public String toString() {return super.toString();}
}
