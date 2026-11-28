package taller03;

/**
 * Interfaz que define el contrato de un minijuego, combinando sus metadatos
 * con el calculo de potencial mediante VisitorMinijuego.
 */
public interface Minijuego extends VisitorMinijuego {
    /**
     * Retorna el nombre del minijuego.
     * return Nombre visible del minijuego.
     */
    String getNombre();

    /**
     * Retorna la descripcion breve del objetivo del minijuego.
     * return Descripcion del minijuego.
     */
    String getDescripcion();

    /**
     * Retorna el nombre de la interfaz de habilidad premiada con multiplicador x1.5.
     * return Nombre de la habilidad premiada.
     */
    String getHabilidadPremiada();
}