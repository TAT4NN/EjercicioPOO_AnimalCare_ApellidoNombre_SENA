package veterinaria;

public abstract class Persona {

    private String nombre;
    private String identificacion;
    private int edad;

    public Persona(String nombre, String identificacion, int edad) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public abstract String describir();

    public abstract double calcularPago();

    @Override
    public String toString() {return getClass().getSimpleName()+
            "\n" + "Nombre: " + nombre +
            "\n" + "Id: " +identificacion+
            "\n" + "Edad: "+edad + " años" +
            "\n" + "Pago: "+ calcularPago() +"$" +
            "\n" + "============================";}
    }

