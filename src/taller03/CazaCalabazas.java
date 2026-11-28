package taller03;

/**
 * Minijuego Caza de Calabazas. Premia la habilidad Mordedor y evalua la capacidad
 * ofensiva y de mordida de cada monstruo.
 */
public class CazaCalabazas implements Minijuego {

    /**
     * Calcula el potencial de un Zombi en Caza de Calabazas.
     * return Potencial calculado.
     */
    @Override
    public double visitar(Zombi zombi) {
        return ((zombi.getFuerzaMordida() * zombi.getVida() / 100.0) + zombi.getResistencia() / 2.0);
    }

    /**
     * Calcula el potencial de un Vampiro en Caza de Calabazas.
     * return Potencial calculado.
     */
    @Override
    public double visitar(Vampiro vampiro) {
        return (vampiro.getFuerza() + vampiro.getVelocidad()) / 3.0;
    }

    /**
     * Calcula el potencial de una Momia en Caza de Calabazas.
     * return Potencial calculado.
     */
    @Override
    public double visitar(Momia momia) {
        return (momia.getLongitudVendajes() * momia.getFuerza()) / 200.0;
    }

    /**
     * Calcula el potencial de un HombreLobo en Caza de Calabazas.
     * return Potencial calculado.
     */
    @Override
    public double visitar(HombreLobo hombreLobo) {
        return (hombreLobo.getFerocidad() * hombreLobo.getFaseLunar() / 4.0) + (hombreLobo.getVelocidad() / 4.0);
    }

    /**
     * Retorna el nombre del minijuego.
     * return "Caza de Calabazas".
     */
    @Override
    public String getNombre() {
        return "Caza de Calabazas";
    }

    /**
     * Retorna la descripcion del minijuego.
     * return Descripcion de Caza de Calabazas.
     */
    @Override
    public String getDescripcion() {
        return "Muerde la mayor cantidad de calabazas del huerto en 60 segundos.";
    }

    /**
     * Retorna la habilidad premiada del minijuego.
     * return "Mordedor".
     */
    @Override
    public String getHabilidadPremiada() {
        return "Mordedor";
    }
}