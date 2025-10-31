package veterinaria;

public class Pasante extends Persona {

    private int horasDePractica;

    public Pasante(java.lang.String nombrePa, String idPa, int edadPa, int horasDePractica) {
        super(nombrePa, idPa, edadPa);
        this.horasDePractica = horasDePractica;
    }


    public String describir(){
        return "Soy un pasante en formación en la clínica AnimalCare";
    }

    @Override
    public double calcularPago(){
        return horasDePractica * 8000;
    }

    public String toString(){return super.toString();}
}
