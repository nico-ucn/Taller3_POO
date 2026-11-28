package taller03;

/**
 * Clase abstracta base que representa un monstruo con atributos comunes
 * y estado de uso dentro de una sesion de juego.
 */
public abstract class Monstruo {
    protected String tipo;
    protected int vida;
    protected int velocidad;
    protected int fuerza;
    protected int resistencia;                                                                                                                                                                                                    
    protected boolean usado;

    /**
     * Construye un monstruo con sus estadisticas base e inicializa su estado como no usado.
     */
    public Monstruo(String tipo, int vida, int velocidad, int fuerza, int resistencia) {
        this.tipo = tipo;
        this.vida = vida;
        this.velocidad = velocidad;
        this.fuerza = fuerza;
        this.resistencia = resistencia;
        this.usado = false;
    }

    /**
     * Acepta un visitor de minijuego para calcular el potencial del monstruo segun el desafio.
     * return Potencial calculado en double.
     */
    public abstract double aceptar(VisitorMinijuego visitor);

    /**
     * Genera una cadena resumen con todos los atributos base y propios del monstruo.
     * return Texto formateado con las estadisticas del monstruo.
     */
    public abstract String obtenerResumenAtributos();

    /**
     * Retorna el tipo de monstruo.
     * return Nombre del tipo.
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Retorna la vida base del monstruo.
     * return Puntos de vida.
     */
    public int getVida() {
        return vida;
    }

    /**
     * Retorna la velocidad del monstruo.
     * return Valor de velocidad.
     */
    public int getVelocidad() {
        return velocidad;
    }

    /**
     * Retorna la fuerza del monstruo.
     * return Valor de fuerza.
     */
    public int getFuerza() {
        return fuerza;
    }

    /**
     * Retorna la resistencia del monstruo.
     * return Valor de resistencia.
     */
    public int getResistencia() {
        return resistencia;
    }

    /**
     * Indica si el monstruo ya fue utilizado en la sesion actual.
     * return true si ya se uso; false si sigue disponible.
     */
    public boolean isUsado() {
        return usado;
    }

    /**
     * Actualiza el estado de uso del monstruo en la sesion.
     */
    public void setUsado(boolean usado) {
        this.usado = usado;
    }
}