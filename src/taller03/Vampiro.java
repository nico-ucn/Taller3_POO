package taller03;

/**
 * Representa un monstruo de tipo Vampiro con velocidad de vuelo y resistencia al sol,
 * capaz de morder y volar.
 */
public class Vampiro extends Monstruo implements Mordedor, Volador {
    private int velocidadDeVuelo;
    private int resistenciaAlSol;

    /**
     * Construye un Vampiro con sus estadisticas base y atributos propios.
     */
    public Vampiro(int vida, int velocidad, int fuerza, int resistencia, int velocidadDeVuelo, int resistenciaAlSol) {
        super("Vampiro", vida, velocidad, fuerza, resistencia);
        this.velocidadDeVuelo = velocidadDeVuelo;
        this.resistenciaAlSol = resistenciaAlSol;
    }

    /**
     * Permite que el minijuego visite al vampiro para calcular su potencial.
     * return Potencial del vampiro en el minijuego.
     */
    @Override
    public double aceptar(VisitorMinijuego visitor) {
        return visitor.visitar(this);
    }

    /**
     * Ejecuta la habilidad de mordida del vampiro.
     * return Mensaje descriptivo de la accion.
     */
    @Override
    public String morder() {
        return "¡El vampiro utiliza sus colmillos y empieza a morder!";
    }

    /**
     * Ejecuta la habilidad de vuelo del vampiro.
     * return Mensaje descriptivo de la accion.
     */
    @Override
    public String volar() {
        return "¡El vampiro se eleva por los aires y vuela!";
    }

    /**
     * Retorna el resumen de atributos base mas velocidad de vuelo y resistencia al sol.
     * return Texto con las estadisticas del vampiro.
     */
    @Override
    public String obtenerResumenAtributos() {
        return tipo + " | Vida " + vida + " | Vel " + velocidad + " | Fue " + fuerza + " | Res " + resistencia + " | Vuelo " + velocidadDeVuelo + " | Sol " + resistenciaAlSol;
    }

    /**
     * Retorna la velocidad de vuelo del vampiro.
     * return Valor de velocidad de vuelo.
     */
    public int getVelocidadDeVuelo() {
        return velocidadDeVuelo;
    }

    /**
     * Retorna la resistencia al sol del vampiro.
     * return Valor de resistencia al sol.
     */
    public int getResistenciaAlSol() {
        return resistenciaAlSol;
    }
}