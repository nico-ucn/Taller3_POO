package taller03;

/**
 * Representa a un jugador registrado junto con su puntaje maximo historico.
 */
public class Jugador {
    private String nombre;
    private int puntajeMaximo;

    /**
     * Construye un jugador con su nombre y puntaje maximo registrado.
     */
    public Jugador(String nombre, int puntajeMaximo) {
        this.nombre = nombre;
        this.puntajeMaximo = puntajeMaximo;
    }

    /**
     * Retorna el puntaje maximo historico del jugador.
     * return Puntaje maximo.
     */
    public int getPuntajeMaximo() {
        return puntajeMaximo;
    }

    /**
     * Actualiza el puntaje maximo historico del jugador.
     */
    public void setPuntajeMaximo(int puntajeMaximo) {
        this.puntajeMaximo = puntajeMaximo;
    }

    /**
     * Retorna el nombre del jugador.
     * return Nombre del jugador.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Formatea los datos del jugador para persistencia en Registros.txt.
     * return Cadena con formato "Nombre;PuntajeMaximo".
     */
    public String aFormatoArchivo() {
        return nombre + ";" + puntajeMaximo;
    }
}