package taller03;

/**
 * Minijuego Sobrevivir al Amanecer. Premia la habilidad Regenerable y evalua
 * la resistencia y supervivencia de cada monstruo ante los primeros rayos de sol.
 */
public class SobrevivirAmanecer implements Minijuego {

    /**
     * Calcula el potencial de un Zombi en Sobrevivir al Amanecer.
     * return Potencial calculado.
     */
    @Override
    public double visitar(Zombi zombi) {
        return (zombi.getResistencia() * zombi.getVida()) / 100.0;
    }

    /**
     * Calcula el potencial de un Vampiro en Sobrevivir al Amanecer.
     * return Potencial calculado.
     */
    @Override
    public double visitar(Vampiro vampiro) {
        return (vampiro.getResistencia() * vampiro.getResistenciaAlSol()) / 100.0;
    }

    /**
     * Calcula el potencial de una Momia en Sobrevivir al Amanecer.
     * return Potencial calculado.
     */
    @Override
    public double visitar(Momia momia) {
        return ((momia.getResistencia() + momia.getVida()) / 2.0) * (1.0 + (momia.getLongitudVendajes() / 300.0));
    }

    /**
     * Calcula el potencial de un HombreLobo en Sobrevivir al Amanecer.
     * return Potencial calculado.
     */
    @Override
    public double visitar(HombreLobo hombreLobo) {
        return ((hombreLobo.getResistencia() + hombreLobo.getVida()) / 2.0) * ((5.0 - hombreLobo.getFaseLunar()) / 4.0);
    }

    /**
     * Retorna el nombre del minijuego.
     * return "Sobrevivir al Amanecer".
     */
    @Override
    public String getNombre() {
        return "Sobrevivir al Amanecer";
    }

    /**
     * Retorna la descripcion del minijuego.
     * return Descripcion de Sobrevivir al Amanecer.
     */
    @Override
    public String getDescripcion() {
        return "Aguanta en pie cuando salgan los primeros rayos de sol.";
    }

    /**
     * Retorna la habilidad premiada del minijuego.
     * return "Regenerable".
     */
    @Override
    public String getHabilidadPremiada() {
        return "Regenerable";
    }
}