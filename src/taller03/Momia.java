package taller03;

/**
 * Representa un monstruo de tipo Momia con longitud de vendajes,
 * capaz de regenerarse y enfurecerse.
 */
public class Momia extends Monstruo implements Regenerable, Furioso {
    private int longitudVendajes;

    /**
     * Construye una Momia con sus estadisticas base y longitud de vendajes.
     */
    public Momia(int vida, int velocidad, int fuerza, int resistencia, int longitudVendajes) {
        super("Momia", vida, velocidad, fuerza, resistencia);
        this.longitudVendajes = longitudVendajes;
    }

    /**
     * Ejecuta la habilidad de furia de la momia.
     * return Mensaje descriptivo de la accion.
     */
    @Override
    public String enfurecerse() {
        return "¡La momia se llena de furia!";
    }

    /**
     * Ejecuta la habilidad de regeneracion de la momia.
     * return Mensaje descriptivo de la accion.
     */
    @Override
    public String regenerarse() {
        return "¡La momia usa la habilidad de regenerarse!";
    }

    /**
     * Permite que el minijuego visite a la momia para calcular su potencial.
     * return Potencial de la momia en el minijuego.
     */
    @Override
    public double aceptar(VisitorMinijuego visitor) {
        return visitor.visitar(this);
    }

    /**
     * Retorna el resumen de atributos base mas la longitud de vendajes.
     * return Texto con las estadisticas de la momia.
     */
    @Override
    public String obtenerResumenAtributos() {
        return tipo + " | Vida " + vida + " | Vel " + velocidad + " | Fue " + fuerza + " | Res " + resistencia + " | Vendajes " + longitudVendajes;
    }

    /**
     * Retorna la longitud de vendajes de la momia.
     * return Longitud en metros.
     */
    public int getLongitudVendajes() {
        return longitudVendajes;
    }
}