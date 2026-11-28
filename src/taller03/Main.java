//Nicolas Lucero - 22.221.136-0 - ICCI
package taller03;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

/**
 * Clase principal encargada de la entrada/salida por consola, lectura y escritura
 * de archivos y navegacion de menus.
 */
public class Main {

    private static final String ARCHIVO_MONSTRUOS = "Monstruos.txt";
    private static final String ARCHIVO_REGISTROS = "Registros.txt";

    /**
     * Punto de entrada de la aplicacion. Carga los archivos iniciales y ejecuta el menu principal.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Sistema sistema = new Sistema();

        cargarArchivoMonstruos(sistema);
        cargarArchivoRegistros(sistema);

        if (sistema.getCantidadMonstruos() == 0) {
            System.out.println("No hay monstruos validos cargados. Revisa Monstruos.txt antes de jugar.");
            scanner.close();
            return;
        }
        ejecutarMenuPrincipal(scanner, sistema);
        scanner.close();
    }

    /**
     * Lee el archivo Monstruos.txt linea por linea y envia los datos separados al sistema.
     */
    private static void cargarArchivoMonstruos(Sistema sistema) {
        File archivo = new File(ARCHIVO_MONSTRUOS);
        if (!archivo.exists()) {
            System.out.println("Advertencia: no se encontro " + ARCHIVO_MONSTRUOS + ".");
            return;
        }
        int lineaNumero = 0;
        int validos = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lineaNumero++;
                if (linea.strip().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split(";");
                if (sistema.cargarMonstruo(partes)) {
                    validos++;
                } else {
                    System.out.println("Linea " + lineaNumero + " de " + ARCHIVO_MONSTRUOS + " descartada por formato o rango invalido.");
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer " + ARCHIVO_MONSTRUOS + ": " + e.getMessage());
        }

        System.out.println("Monstruos validos cargados: " + validos);
    }

    /**
     * Lee el archivo Registros.txt linea por linea y envia los registros historicos al sistema.
     */
    private static void cargarArchivoRegistros(Sistema sistema) {
        File archivo = new File(ARCHIVO_REGISTROS);
        if (!archivo.exists()) {
            System.out.println("Aviso: no se encontro " + ARCHIVO_REGISTROS + ". Se creara al guardar si corresponde.");
            return;
        }
        int lineaNumero = 0;
        int validos = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lineaNumero++;
                if (linea.strip().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split(";");
                if (sistema.cargarJugador(partes)) {
                    validos++;
                } else {
                    System.out.println("Linea " + lineaNumero + " de " + ARCHIVO_REGISTROS + " descartada por formato invalido.");
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer " + ARCHIVO_REGISTROS + ": " + e.getMessage());
        }

        System.out.println("Registros validos cargados: " + validos);
    }

    /**
     * Sobrescribe el archivo Registros.txt con la lista actualizada de records de jugadores.
     */
    private static void guardarArchivoRegistros(Sistema sistema) {
        ArrayList<String> lineas = sistema.obtenerLineasRegistros();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_REGISTROS))) {
            for (String linea : lineas) {
                bw.write(linea);
                bw.newLine();
            }
            System.out.println("Registros guardados en " + ARCHIVO_REGISTROS + ".");
        } catch (IOException e) {
            System.out.println("Error al guardar " + ARCHIVO_REGISTROS + ": " + e.getMessage());
        }
    }

    /**
     * Solicita un numero entero por consola validando que este dentro del rango permitido.
     * return Entero valido dentro de [min, max].
     */
    private static int leerEnteroEnRango(Scanner scanner, String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().strip();
            try {
                int valor = Integer.parseInt(entrada);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.println("[!] Opcion fuera de rango. Intente nuevamente.");
            } catch (NumberFormatException e) {
                System.out.println("[!] Debe ingresar un numero. Intente nuevamente.");
            }
        }
    }

    /**
     * Gestiona el ciclo de inicio de sesion y el menu principal de opciones del jugador.
     */
    private static void ejecutarMenuPrincipal(Scanner scanner, Sistema sistema) {
        boolean salirPrograma = false;

        while (!salirPrograma) {
            String nombreJugador = "";
            while (true) {
                System.out.print("\nIngrese su nombre de usuario: ");
                nombreJugador = scanner.nextLine().strip();
                if (nombreJugador.isEmpty()) {
                    System.out.println("[!] El nombre no puede estar vacio.");
                } else if (nombreJugador.contains(";")) {
                    System.out.println("[!] El nombre no puede contener el caracter ';'.");
                } else {
                    break;
                }
            }

            int recordPrevio = sistema.iniciarSesion(nombreJugador);
            if (recordPrevio >= 0) {
                System.out.println("¡Bienvenido de vuelta, " + sistema.getUsuarioActual()
                        + "! Tu record actual es de " + recordPrevio + " puntos.");
            } else {
                System.out.println("¡Bienvenido, " + sistema.getUsuarioActual()
                        + "! Es tu primera vez jugando.");
            }

            boolean cerrarSesionActual = false;
            while (!cerrarSesionActual && !salirPrograma) {
                System.out.println("\n------ MENU PRINCIPAL (" + sistema.getUsuarioActual()
                        + " | Puntaje: " + sistema.getPuntajeSesion() + ") ------");
                System.out.println("1) Jugar un minijuego");
                System.out.println("2) Ver catalogo de monstruos");
                System.out.println("3) Ver historial de la sesion");
                System.out.println("4) Ver ranking de jugadores");
                System.out.println("5) Terminar sesion");
                System.out.println("6) Salir");

                int opcion = leerEnteroEnRango(scanner, "> ", 1, 6);

                switch (opcion) {
                    case 1:
                        menuJugarMinijuego(scanner, sistema);
                        break;
                    case 2:
                        mostrarCatalogoMonstruos(sistema);
                        break;
                    case 3:
                        mostrarHistorialSesion(sistema);
                        break;
                    case 4:
                        mostrarRankingJugadores(sistema);
                        break;
                    case 5:
                        procesarCierreSesion(sistema);
                        cerrarSesionActual = true;
                        break;
                    case 6:
                        procesarCierreSesion(sistema);
                        System.out.println("¡Hasta luego!");
                        salirPrograma = true;
                        break;
                    default:
                        break;
                }
            }
        }
    }

    /**
     * Ejecuta el cierre de sesion mostrando el puntaje total, evaluando records
     * y reescribiendo el archivo Registros.txt.
     */
    private static void procesarCierreSesion(Sistema sistema) {
        int estadoCierre = sistema.finalizarSesion();
        if (estadoCierre == 0) {
            System.out.println("No jugaste ningun minijuego, no se guardo registro.");
            return;
        }

        System.out.println("Sesion terminada. Puntaje total: " + sistema.getPuntajeSesion() + " puntos.");
        if (estadoCierre == 1) {
            System.out.println("¡Nuevo registro creado con " + sistema.getPuntajeSesion() + " puntos!");
        } else if (estadoCierre == 2) {
            System.out.println("¡Felicitaciones! Superaste tu record anterior.");
        } else {
            System.out.println("No superaste tu record anterior. ¡Suerte para la proxima!");
        }
        guardarArchivoRegistros(sistema);
    }

    /**
     * Gestiona el flujo de seleccion de minijuego, monstruo y habilidad,
     * permitiendo volver atras con la opcion 0 en cada paso.
     */
    private static void menuJugarMinijuego(Scanner scanner, Sistema sistema) {
        ArrayList<Monstruo> disponibles = sistema.getMonstruosDisponibles();
        if (disponibles.isEmpty()) {
            System.out.println("Ya no quedan monstruos disponibles en esta sesion.");
            return;
        }

        while (true) {
            boolean hayMinijuegosPendientes = false;
            System.out.println("\n------ MINIJUEGOS ------");
            for (int i = 0; i < sistema.getCantidadMinijuegos(); i++) {
                Minijuego mj = sistema.getMinijuego(i);
                if (sistema.estaMinijuegoJugado(i)) {
                    System.out.println((i + 1) + ") " + mj.getNombre()
                            + " [JUGADO - " + sistema.getPuntajeMinijuego(i) + " pts]");
                } else {
                    System.out.println((i + 1) + ") " + mj.getNombre() + " [PENDIENTE]");
                    hayMinijuegosPendientes = true;
                }
            }
            System.out.println("0) Volver");

            if (!hayMinijuegosPendientes) {
                System.out.println("Ya completaste todos los minijuegos en esta sesion.");
                return;
            }

            int opcionMj = leerEnteroEnRango(scanner, "> ", 0, sistema.getCantidadMinijuegos());
            if (opcionMj == 0) {
                return;
            }

            int indiceElegido = opcionMj - 1;
            if (sistema.estaMinijuegoJugado(indiceElegido)) {
                System.out.println("[!] Ya jugaste " + sistema.getMinijuego(indiceElegido).getNombre() + " en esta sesion.");
                continue;
            }

            Minijuego minijuego = sistema.getMinijuego(indiceElegido);
            System.out.println("\n" + minijuego.getNombre() + ": " + minijuego.getDescripcion());

            while (true) {
                System.out.println("\nElige el monstruo en el que te transformaras:");
                for (int i = 0; i < disponibles.size(); i++) {
                    Monstruo m = disponibles.get(i);
                    System.out.println((i + 1) + ") " + m.obtenerResumenAtributos());
                }
                System.out.println("0) Volver");

                int opcionMonstruo = leerEnteroEnRango(scanner, "> ", 0, disponibles.size());
                if (opcionMonstruo == 0) {
                    break;
                }

                Monstruo monstruoElegido = disponibles.get(opcionMonstruo - 1);
                double potencial = sistema.calcularPotencial(monstruoElegido, minijuego);
                double potencialRedondeado = Math.round(potencial * 100.0) / 100.0;

                System.out.println("\nTe comes un dulce de dudosa procedencia...");
                System.out.println("Potencial para " + minijuego.getNombre() + ": " + potencialRedondeado);

                ArrayList<String> habilidades = sistema.obtenerHabilidadesDisponibles(monstruoElegido);
                System.out.println("\n¿Quieres usar una habilidad?");
                for (int i = 0; i < habilidades.size(); i++) {
                    System.out.println((i + 1) + ") " + habilidades.get(i));
                }
                System.out.println((habilidades.size() + 1) + ") No usar habilidad");
                System.out.println("0) Volver");

                int opcionHab = leerEnteroEnRango(scanner, "> ", 0, habilidades.size() + 1);
                if (opcionHab == 0) {
                    continue;
                }

                String habilidadElegida = "Ninguna";
                if (opcionHab <= habilidades.size()) {
                    habilidadElegida = habilidades.get(opcionHab - 1);
                }

                String[] resultado = sistema.jugarMinijuego(indiceElegido, monstruoElegido, habilidadElegida);
                if (!resultado[0].isEmpty()) {
                    System.out.println(resultado[0]);
                }
                if (!resultado[1].isEmpty()) {
                    System.out.println(resultado[1]);
                }
                System.out.println(">> Puntaje obtenido: " + resultado[2] + " puntos");
                return;
            }
        }
    }

    /**
     * Muestra todos los monstruos cargados con sus atributos, habilidades y estado de uso.
     */
    private static void mostrarCatalogoMonstruos(Sistema sistema) {
        ArrayList<Monstruo> lista = sistema.getMonstruos();
        System.out.println("\n------ CATALOGO DE MONSTRUOS ------");
        for (int i = 0; i < lista.size(); i++) {
            Monstruo m = lista.get(i);
            ArrayList<String> habs = sistema.obtenerHabilidadesDisponibles(m);
            String textoHabilidades = String.join(", ", habs);
            String estado;
            if (m.isUsado()) {
                estado = "Usado en sesion";
            } else {
                estado = "Disponible";
            }
            System.out.println((i + 1) + ") " + m.obtenerResumenAtributos()
                    + " | Habilidades: " + textoHabilidades + " [" + estado + "]");
        }
    }

    /**
     * Muestra el historial de jugadas de la sesion actual y el puntaje acumulado.
     */
    private static void mostrarHistorialSesion(Sistema sistema) {
        LinkedList<RegistroHistorial> hist = sistema.getHistorial();
        System.out.println("\n------ HISTORIAL DE LA SESION ------");
        if (hist.isEmpty()) {
            System.out.println("Aun no has jugado minijuegos en esta sesion.");
            return;
        }
        int numero = 1;
        for (RegistroHistorial reg : hist) {
            System.out.println(numero + ". " + reg.obtenerResumen());
            numero++;
        }
        System.out.println("Puntaje acumulado: " + sistema.getPuntajeSesion() + " pts");
    }

    /**
     * Muestra el ranking historico ordenado de mayor a menor puntaje.
     */
    private static void mostrarRankingJugadores(Sistema sistema) {
        ArrayList<Jugador> ranking = sistema.obtenerRankingOrdenado();
        System.out.println("\n------ RANKING ------");
        if (ranking.isEmpty()) {
            System.out.println("No hay jugadores registrados todavia.");
            return;
        }
        for (int i = 0; i < ranking.size(); i++) {
            Jugador j = ranking.get(i);
            System.out.println((i + 1) + ". " + j.getNombre() + " - " + j.getPuntajeMaximo() + " pts");
        }
    }
}