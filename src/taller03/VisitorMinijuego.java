package taller03;

/**
 * Interfaz del patron Visitor que permite calcular el potencial de cada subclase
 * de monstruo en un minijuego especifico.
 */
public interface VisitorMinijuego {
    /**
     * Calcula el potencial de un Zombi en el minijuego.
     * return Potencial calculado.
     */
    double visitar(Zombi zombi);

    /**
     * Calcula el potencial de un Vampiro en el minijuego.
     * return Potencial calculado.
     */
    double visitar(Vampiro vampiro);

    /**
     * Calcula el potencial de una Momia en el minijuego.
     * return Potencial calculado.
     */
    double visitar(Momia momia);

    /**
     * Calcula el potencial de un HombreLobo en el minijuego.
     * return Potencial calculado.
     */
    double visitar(HombreLobo hombreLobo);
}