package taller03;

import java.util.ArrayList;
import java.util.LinkedList;

/**
 * Clase controladora que gestiona la logica del juego, las colecciones de datos,
 * las validaciones y el estado de la sesion.
 */
public class Sistema {
    private ArrayList<Monstruo> monstruos;
    private ArrayList<Jugador> jugadores;
    private LinkedList<RegistroHistorial> historial;
    private ArrayList<Minijuego> minijuegos;

    private String usuarioActual;
    private int puntajeSesion;
    private boolean[] minijuegosJugados;
    private int[] puntajesMinijuegos;

    /**
     * Inicializa las colecciones del sistema y registra los 4 minijuegos disponibles.
     */
    public Sistema() {
        this.monstruos = new ArrayList<>();
        this.jugadores = new ArrayList<>();
        this.historial = new LinkedList<>();
        this.minijuegos = new ArrayList<>();

        this.minijuegos.add(new CarreraCementerio());
        this.minijuegos.add(new CazaCalabazas());
        this.minijuegos.add(new LanzaLapidas());
        this.minijuegos.add(new SobrevivirAmanecer());

        this.minijuegosJugados = new boolean[4];
        this.puntajesMinijuegos = new int[4];
        this.puntajeSesion = 0;
        this.usuarioActual = "";
    }

    /**
     * Verifica si un valor entero se encuentra dentro de un rango inclusivo.
     */
    private boolean enRango(int valor, int min, int max) {
        return valor >= min && valor <= max;
    }

    /**
     * Valida los campos de una linea de Monstruos.txt, crea la subclase correspondiente
     * y la agrega al catalogo de monstruos.
     */
    public boolean cargarMonstruo(String[] partes) {
        if (partes == null || partes.length < 6) {
            return false;
        }
        try {
            String tipo = partes[0].strip();
            int vida = Integer.parseInt(partes[1].strip());
            int velocidad = Integer.parseInt(partes[2].strip());
            int fuerza = Integer.parseInt(partes[3].strip());
            int resistencia = Integer.parseInt(partes[4].strip());

            if (!enRango(vida, 1, 200) || !enRango(velocidad, 1, 100)
                    || !enRango(fuerza, 1, 100) || !enRango(resistencia, 1, 100)) {
                return false;
            }

            if (tipo.equals("Zombi") && partes.length == 6) {
                int mordida = Integer.parseInt(partes[5].strip());
                if (!enRango(mordida, 1, 100)) {
                    return false;
                }
                monstruos.add(new Zombi(vida, velocidad, fuerza, resistencia, mordida));
                return true;
            } else if (tipo.equals("Vampiro") && partes.length == 7) {
                int vuelo = Integer.parseInt(partes[5].strip());
                int sol = Integer.parseInt(partes[6].strip());
                if (!enRango(vuelo, 1, 100) || !enRango(sol, 1, 100)) {
                    return false;
                }
                monstruos.add(new Vampiro(vida, velocidad, fuerza, resistencia, vuelo, sol));
                return true;
            } else if (tipo.equals("Momia") && partes.length == 6) {
                int vendajes = Integer.parseInt(partes[5].strip());
                if (!enRango(vendajes, 1, 300)) {
                    return false;
                }
                monstruos.add(new Momia(vida, velocidad, fuerza, resistencia, vendajes));
                return true;
            } else if (tipo.equals("HombreLobo") && partes.length == 7) {
                int ferocidad = Integer.parseInt(partes[5].strip());
                int faseLunar = Integer.parseInt(partes[6].strip());
                if (!enRango(ferocidad, 1, 100) || !enRango(faseLunar, 1, 4)) {
                    return false;
                }
                monstruos.add(new HombreLobo(vida, velocidad, fuerza, resistencia, ferocidad, faseLunar));
                return true;
            }
            return false;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Valida los campos de una linea de Registros.txt y agrega al jugador historico.
     * return true si el registro es valido; false si tiene formato o valores invalidos.
     */
    public boolean cargarJugador(String[] partes) {
        if (partes == null || partes.length != 2) {
            return false;
        }
        try {
            String nombre = partes[0].strip();
            int puntaje = Integer.parseInt(partes[1].strip());
            if (nombre.isEmpty() || nombre.contains(";") || puntaje < 0) {
                return false;
            }
            jugadores.add(new Jugador(nombre, puntaje));
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Inicia una nueva sesion de juego reiniciando puntaje, historial, minijuegos jugados
     * y disponibilidad de monstruos.
     * return Record historico si el jugador ya existia; -1 si es un jugador nuevo.
     */
    public int iniciarSesion(String nombreUsuario) {
        this.usuarioActual = nombreUsuario.strip();
        this.puntajeSesion = 0;
        this.historial.clear();
        this.minijuegosJugados = new boolean[4];
        this.puntajesMinijuegos = new int[4];

        for (Monstruo m : monstruos) {
            m.setUsado(false);
        }

        for (Jugador j : jugadores) {
            if (j.getNombre().equalsIgnoreCase(this.usuarioActual)) {
                this.usuarioActual = j.getNombre();
                return j.getPuntajeMaximo();
            }
        }
        return -1;
    }

    /**
     * Retorna el nombre del usuario de la sesion activa.
     */
    public String getUsuarioActual() {
        return usuarioActual;
    }

    /**
     * Retorna el puntaje acumulado en la sesion actual.
     */
    public int getPuntajeSesion() {
        return puntajeSesion;
    }

    /**
     * Retorna la cantidad total de minijuegos configurados.
     */
    public int getCantidadMinijuegos() {
        return minijuegos.size();
    }

    /**
     * Obtiene un minijuego segun su indice en la lista.
     *  indice Indice del minijuego (0 a 3).
     * return Objeto Minijuego correspondiente o null si el indice es invalido.
     */
    public Minijuego getMinijuego(int indice) {
        if (indice < 0 || indice >= minijuegos.size()) {
            return null;
        }
        return minijuegos.get(indice);
    }

    /**
     * Indica si un minijuego ya fue jugado en la sesion actual.
     * return true si ya se jugo o el indice es invalido; false si esta pendiente.
     */
    public boolean estaMinijuegoJugado(int indice) {
        if (indice < 0 || indice >= minijuegosJugados.length) {
            return true;
        }
        return minijuegosJugados[indice];
    }

    /**
     * Retorna el puntaje obtenido en un minijuego durante la sesion actual.
     * return Puntaje registrado para ese minijuego.
     */
    public int getPuntajeMinijuego(int indice) {
        if (indice < 0 || indice >= puntajesMinijuegos.length) {
            return 0;
        }
        return puntajesMinijuegos[indice];
    }

    /**
     * Filtra y retorna los monstruos que aun no han sido usados en la sesion actual.
     * return Lista de monstruos disponibles.
     */
    public ArrayList<Monstruo> getMonstruosDisponibles() {
        ArrayList<Monstruo> disponibles = new ArrayList<>();
        for (Monstruo m : monstruos) {
            if (!m.isUsado()) {
                disponibles.add(m);
            }
        }
        return disponibles;
    }

    /**
     * Calcula el potencial de un monstruo en un minijuego usando el patron Visitor.
     * return Potencial calculado en double.
     */
    public double calcularPotencial(Monstruo monstruo, Minijuego minijuego) {
        if (monstruo == null || minijuego == null) {
            return 0.0;
        }
        return monstruo.aceptar(minijuego);
    }

    /**
     * Detecta mediante instanceof las interfaces de habilidad que implementa un monstruo.
     * return Lista con los nombres de las habilidades disponibles.
     */
    public ArrayList<String> obtenerHabilidadesDisponibles(Monstruo monstruo) {
        ArrayList<String> habilidades = new ArrayList<>();
        if (monstruo == null) {
            return habilidades;
        }
        if (monstruo instanceof Mordedor) {
            habilidades.add("Morder");
        }
        if (monstruo instanceof Volador) {
            habilidades.add("Volar");
        }
        if (monstruo instanceof Regenerable) {
            habilidades.add("Regenerarse");
        }
        if (monstruo instanceof Furioso) {
            habilidades.add("Enfurecerse");
        }
        return habilidades;
    }

    /**
     * Ejecuta una partida de minijuego con el monstruo y la habilidad elegida,
     * aplica multiplicador si coincide con la habilidad premiada y actualiza el historial.
     * return Arreglo  [mensajeHabilidad, mensajeEfecto, puntajeObtenido].
     */
    public String[] jugarMinijuego(int indiceMinijuego, Monstruo monstruo, String nombreHabilidad) {
        if (indiceMinijuego < 0 || indiceMinijuego >= minijuegos.size()
                || minijuegosJugados[indiceMinijuego] || monstruo == null || monstruo.isUsado()) {
            return new String[] { "", "No se pudo ejecutar el minijuego.", "0" };
        }

        Minijuego minijuego = minijuegos.get(indiceMinijuego);
        double potencial = calcularPotencial(monstruo, minijuego);

        String mensajeHabilidad = "";
        String mensajeEfecto = "";
        String habilidadRegistrada = "Ninguna";
        double multiplicador = 1.0;

        if (nombreHabilidad != null && !nombreHabilidad.equals("Ninguna")) {
            habilidadRegistrada = nombreHabilidad;
            String interfazUsada = "";

            if (nombreHabilidad.equals("Morder") && monstruo instanceof Mordedor) {
                mensajeHabilidad = ((Mordedor) monstruo).morder();
                interfazUsada = "Mordedor";
            } else if (nombreHabilidad.equals("Volar") && monstruo instanceof Volador) {
                mensajeHabilidad = ((Volador) monstruo).volar();
                interfazUsada = "Volador";
            } else if (nombreHabilidad.equals("Regenerarse") && monstruo instanceof Regenerable) {
                mensajeHabilidad = ((Regenerable) monstruo).regenerarse();
                interfazUsada = "Regenerable";
            } else if (nombreHabilidad.equals("Enfurecerse") && monstruo instanceof Furioso) {
                mensajeHabilidad = ((Furioso) monstruo).enfurecerse();
                interfazUsada = "Furioso";
            }

            if (interfazUsada.equals(minijuego.getHabilidadPremiada())) {
                multiplicador = 1.5;
                mensajeEfecto = "¡La habilidad fue efectiva! Puntaje x1.5";
            } else {
                multiplicador = 1.0;
                mensajeEfecto = "La habilidad no tuvo efecto en este minijuego.";
            }
        }

        int puntaje = (int) Math.round(potencial * 10.0 * multiplicador);

        monstruo.setUsado(true);
        minijuegosJugados[indiceMinijuego] = true;
        puntajesMinijuegos[indiceMinijuego] = puntaje;
        puntajeSesion += puntaje;

        historial.add(new RegistroHistorial(
                minijuego.getNombre(), monstruo.getTipo(), habilidadRegistrada, puntaje));

        return new String[] { mensajeHabilidad, mensajeEfecto, String.valueOf(puntaje) };
    }

    /**
     * Retorna el catalogo completo de monstruos cargados.
     * return Lista de todos los monstruos.
     */
    public ArrayList<Monstruo> getMonstruos() {
        return monstruos;
    }

    /**
     * Retorna el historial de jugadas de la sesion actual almacenado en LinkedList.
     * return LinkedList con los registros de la sesion.
     */
    public LinkedList<RegistroHistorial> getHistorial() {
        return historial;
    }

    /**
     * Retorna una copia ordenada de los jugadores de mayor a menor puntaje maximo,
     * desempatando alfabeticamente por nombre mediante ordenamiento burbuja manual.
     * return Lista ordenada de jugadores.
     */
    public ArrayList<Jugador> obtenerRankingOrdenado() {
        ArrayList<Jugador> ranking = new ArrayList<>();
        for (Jugador j : jugadores) {
            ranking.add(j);
        }
        for (int i = 0; i < ranking.size() - 1; i++) {
            for (int j = 0; j < ranking.size() - 1 - i; j++) {
                Jugador actual = ranking.get(j);
                Jugador siguiente = ranking.get(j + 1);

                boolean debeIntercambiar = false;
                if (siguiente.getPuntajeMaximo() > actual.getPuntajeMaximo()) {
                    debeIntercambiar = true;
                } else if (siguiente.getPuntajeMaximo() == actual.getPuntajeMaximo()
                        && siguiente.getNombre().compareToIgnoreCase(actual.getNombre()) < 0) {
                    debeIntercambiar = true;
                }
                if (debeIntercambiar) {
                    ranking.set(j, siguiente);
                    ranking.set(j + 1, actual);
                }
            }
        }
        return ranking;
    }

    /**
     * Genera las lineas en formato texto para guardar en Registros.txt.
     * return Lista de lineas formateadas como Nombre;PuntajeMaximo.
     */
    public ArrayList<String> obtenerLineasRegistros() {
        ArrayList<String> lineas = new ArrayList<>();
        for (Jugador j : jugadores) {
            lineas.add(j.aFormatoArchivo());
        }
        return lineas;
    }

    /**
     * Evalua el cierre de sesion segun R8 y actualiza el record si corresponde.
     * return Codigo de resultado: 0 = no jugo minijuegos, 1 = nuevo jugador registrado,
     *         2 = jugador existente supero su record, 3 = jugador existente no supero su record.
     */
    public int finalizarSesion() {
        if (usuarioActual == null || usuarioActual.strip().isEmpty() || historial.isEmpty()) {
            return 0;
        }

        String nombreLimpio = usuarioActual.strip();

        for (Jugador j : jugadores) {
            if (j.getNombre().equalsIgnoreCase(nombreLimpio)) {
                if (puntajeSesion > j.getPuntajeMaximo()) {
                    j.setPuntajeMaximo(puntajeSesion);
                    return 2;
                }
                return 3;
            }
        }

        jugadores.add(new Jugador(nombreLimpio, puntajeSesion));
        return 1;
    }

    /**
     * Retorna la cantidad total de monstruos validos cargados.
     * return Numero de monstruos cargados.
     */
    public int getCantidadMonstruos() {
        return monstruos.size();
    }
}