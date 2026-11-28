package taller03;

/**
 * Representa un monstruo de tipo HombreLobo con ferocidad y fase lunar,
 * capaz de enfurecerse y morder.
 */
public class HombreLobo extends Monstruo implements Furioso, Mordedor {
    private int ferocidad;
    private int faseLunar;

    /**
     * Construye un HombreLobo con sus estadisticas base, ferocidad y fase lunar.
     */
    public HombreLobo(int vida, int velocidad, int fuerza, int resistencia, int ferocidad, int faseLunar) {
        super("HombreLobo", vida, velocidad, fuerza, resistencia);
        this.ferocidad = ferocidad;
        this.faseLunar = faseLunar;
    }

    /**
     * Ejecuta la habilidad de mordida del hombre lobo.
     * return Mensaje descriptivo de la accion.
     */
    @Override
    public String morder() {
        return "¡El hombre lobo lanza un mordisco!";
    }

    /**
     * Ejecuta la habilidad de furia del hombre lobo.
     * return Mensaje descriptivo de la accion.
     */
    @Override
    public String enfurecerse() {
        return "¡El hombre lobo aúlla perdiendo el control por la furia!";
    }

    /**
     * Permite que el minijuego visite al hombre lobo para calcular su potencial.
     * return Potencial del hombre lobo en el minijuego.
     */
    @Override
    public double aceptar(VisitorMinijuego visitor) {
        return visitor.visitar(this);
    }

    /**
     * Retorna el resumen de atributos base mas ferocidad y fase lunar.
     * return Texto con las estadisticas del hombre lobo.
     */
    @Override
    public String obtenerResumenAtributos() {
        return tipo + " | Vida " + vida + " | Vel " + velocidad + " | Fue " + fuerza + " | Res " + resistencia + " | Ferocidad " + ferocidad + " | Luna " + faseLunar;
    }

    /**
     * Retorna el nivel de ferocidad del hombre lobo.
     * return Valor de ferocidad.
     */
    public int getFerocidad() {
        return ferocidad;
    }

    /**
     * Retorna la fase lunar del hombre lobo.
     * return Fase lunar (1 a 4).
     */
    public int getFaseLunar() {
        return faseLunar;
    }
}