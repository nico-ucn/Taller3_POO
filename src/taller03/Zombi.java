package taller03;

/**
 * Representa un monstruo de tipo Zombi con atributo propio de fuerza de mordida
 * y habilidades de morder y regenerarse.
 */
public class Zombi extends Monstruo implements Mordedor, Regenerable {
    private int fuerzaMordida;

    /**
     * Construye un Zombi con sus estadisticas base y fuerza de mordida.
     */
    public Zombi(int vida, int velocidad, int fuerza, int resistencia, int fuerzaMordida) {
        super("Zombi", vida, velocidad, fuerza, resistencia);
        this.fuerzaMordida = fuerzaMordida;
    }

    /**
     * Ejecuta la habilidad de regeneracion del zombi.
     * return Mensaje descriptivo de la accion.
     */
    @Override
    public String regenerarse() {
        return "¡El zombi Usa la habilidad de regenerarse!";
    }

    /**
     * Ejecuta la habilidad de mordida del zombi.
     * return Mensaje descriptivo de la accion.
     */
    @Override
    public String morder() {
        return "¡El zombi clava sus dientes con una fuerza de mordida brutal!";
    }

    /**
     * Permite que el minijuego visite al zombi para calcular su potencial.
     * return Potencial del zombi en el minijuego.
     */
    @Override
    public double aceptar(VisitorMinijuego visitor) {
        return visitor.visitar(this);
    }

    /**
     * Retorna el resumen de atributos base mas la fuerza de mordida.
     * return Texto con las estadisticas del zombi.
     */
    @Override
    public String obtenerResumenAtributos() {
        return (tipo + " | Vida " + vida + " | Vel " + velocidad + " | Fue " + fuerza + " | Res " + resistencia + " | Mordida " + fuerzaMordida);
    }

    /**
     * Retorna la fuerza de mordida del zombi.
     * return Valor de fuerza de mordida.
     */
    public int getFuerzaMordida() {
        return fuerzaMordida;
    }
}