package taller03;

/**
 * Almacena el detalle de una jugada individual realizada dentro de una sesion.
 */
public class RegistroHistorial {
    private String nombreMinijuego;
    private String tipoMonstruo;
    private String habilidadUsada;
    private int puntaje;

    /**
     * Construye un registro de historial para una partida de minijuego.
     */
    public RegistroHistorial(String nombreMinijuego, String tipoMonstruo, String habilidadUsada, int puntaje) {
        this.nombreMinijuego = nombreMinijuego;
        this.tipoMonstruo = tipoMonstruo;
        this.habilidadUsada = habilidadUsada;
        this.puntaje = puntaje;
    }

    /**
     * Retorna el nombre del minijuego jugado.
     * return Nombre del minijuego.
     */
    public String getNombreMinijuego() {
        return nombreMinijuego;
    }

    /**
     * Retorna el tipo de monstruo utilizado.
     * return Tipo de monstruo.
     */
    public String getTipoMonstruo() {
        return tipoMonstruo;
    }

    /**
     * Retorna la habilidad utilizada en la jugada.
     * return Nombre de la habilidad o "Ninguna".
     */
    public String getHabilidadUsada() {
        return habilidadUsada;
    }

    /**
     * Retorna el puntaje obtenido en la jugada.
     * return Puntaje en enteros.
     */
    public int getPuntaje() {
        return puntaje;
    }

    /**
     * Genera una representacion textual resumida de la jugada para mostrar en consola.
     * return Texto formateado con minijuego, monstruo, habilidad y puntaje.
     */
    public String obtenerResumen() {
        return nombreMinijuego + " | " + tipoMonstruo + " | Habilidad: " + habilidadUsada + " | " + puntaje + " pts";
    }
}