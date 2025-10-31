package veterinaria;

public class Asistente extends Persona {

    private  int turnosTrabajados;
    private  double pagoPorTurno;


    public Asistente(java.lang.String nombreAs, String idAs, int edadAs, int turnosTrabajados, double pagoPorTurno) {
        super(nombreAs, idAs, edadAs);
        this.turnosTrabajados = turnosTrabajados;
        this.pagoPorTurno = pagoPorTurno;
    }


    public String describir() {
        return "Soy un asistente veterinario" +
                "\n" + prepararEquipo();
    }

    @Override
    public double calcularPago() {
        return turnosTrabajados * pagoPorTurno;
    }

    String prepararEquipo(){
        return "El asistente preparó el equipo médico";
    }

    public String toString(){ return super.toString();}
}
