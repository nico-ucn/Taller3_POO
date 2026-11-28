package taller03;

/**
 * Minijuego Lanzamiento de Lapidas. Premia la habilidad Furioso y calcula el potencial
 * basado principalmente en la fuerza fisica de cada monstruo.
 */
public class LanzaLapidas implements Minijuego {

    /**
     * Calcula el potencial de un Zombi en Lanzamiento de Lapidas.
     * return Potencial calculado.
     */
    @Override
    public double visitar(Zombi zombi) {
        return (zombi.getFuerza() * zombi.getResistencia()) / 100.0;
    }

    /**
     * Calcula el potencial de un Vampiro en Lanzamiento de Lapidas.
     * return Potencial calculado.
     */
    @Override
    public double visitar(Vampiro vampiro) {
        return vampiro.getFuerza() + (vampiro.getVelocidadDeVuelo() / 4.0);
    }

    /**
     * Calcula el potencial de una Momia en Lanzamiento de Lapidas.
     * return Potencial calculado.
     */
    @Override
    public double visitar(Momia momia) {
        return momia.getFuerza() + (momia.getLongitudVendajes() / 10.0);
    }

    /**
     * Calcula el potencial de un HombreLobo en Lanzamiento de Lapidas.
     * return Potencial calculado.
     */
    @Override
    public double visitar(HombreLobo hombreLobo) {
        return hombreLobo.getFuerza() + (hombreLobo.getFerocidad() * hombreLobo.getFaseLunar() / 8.0);
    }

    /**
     * Retorna el nombre del minijuego.
     * return "Lanzamiento de Lápidas".
     */
    @Override
    public String getNombre() {
        return "Lanzamiento de Lápidas";
    }

    /**
     * Retorna la descripcion del minijuego.
     * return Descripcion de Lanzamiento de Lapidas.
     */
    @Override
    public String getDescripcion() {
        return "Lanza una lápida lo más lejos posible.";
    }

    /**
     * Retorna la habilidad premiada del minijuego.
     * return "Furioso".
     */
    @Override
    public String getHabilidadPremiada() {
        return "Furioso";
    }
}