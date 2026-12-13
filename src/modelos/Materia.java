package modelos;

public class Materia {
    private String codigo, nombre;
    private int creditos, horas;

    //constructor
    public Materia(String codigo, String nombre, int creditos, int horas) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.horas = horas;
    }

    //getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public int getHoras() {
        return horas;
    }
}
