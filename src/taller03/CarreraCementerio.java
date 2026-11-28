package taller03;

/**
 * Minijuego Carrera del Cementerio. Premia la habilidad Volador y calcula el potencial
 * segun la velocidad y movilidad de cada monstruo.
 */
public class CarreraCementerio implements Minijuego {

    /**
     * Calcula el potencial de un Zombi en Carrera del Cementerio.
     * return Potencial calculado.
     */
    @Override
    public double visitar(Zombi zombi) {
        return (zombi.getVelocidad() * zombi.getResistencia()) / 100.0;
    }

    /**
     * Calcula el potencial de un Vampiro en Carrera del Cementerio.
     * return Potencial calculado.
     */
    @Override
    public double visitar(Vampiro vampiro) {
        return (vampiro.getVelocidad() + 2.0 * vampiro.getVelocidadDeVuelo()) / 2.0;
    }

    /**
     * Calcula el potencial de una Momia en Carrera del Cementerio.
     * return Potencial calculado.
     */
    @Override
    public double visitar(Momia momia) {
        return (momia.getVelocidad() * 100.0) / (100.0 + momia.getLongitudVendajes());
    }

    /**
     * Calcula el potencial de un HombreLobo en Carrera del Cementerio.
     * return Potencial calculado.
     */
    @Override
    public double visitar(HombreLobo hombreLobo) {
        return (hombreLobo.getVelocidad() + hombreLobo.getFerocidad() / 5.0) * (hombreLobo.getFaseLunar() / 4.0);
    }

    /**
     * Retorna el nombre del minijuego.
     * return "Carrera del Cementerio".
     */
    @Override
    public String getNombre() {
        return "Carrera del Cementerio";
    }

    /**
     * Retorna la descripcion del minijuego.
     * return Descripcion de Carrera del Cementerio.
     */
    @Override
    public String getDescripcion() {
        return "Recorre el cementerio de punta a punta antes de que el sepulturero te vea.";
    }

    /**
     * Retorna la habilidad premiada del minijuego.
     * return "Volador".
     */
    @Override
    public String getHabilidadPremiada() {
        return "Volador";
    }
}