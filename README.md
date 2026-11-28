# Taller 3 POO - Spooky Season (Simulación de Minijuegos de Halloween)

## Descripción del proyecto
Aplicación desarrollada en Java bajo el paradigma de Programación Orientada a Objetos (POO) que simula una competencia de minijuegos de Halloween. Los jugadores pueden iniciar sesión, transformarse en distintos tipos de monstruos (Zombi, Vampiro, Momia y HombreLobo), utilizar habilidades especiales mediante interfaces y competir en cuatro desafíos diferentes utilizando el patrón de diseño Visitor para calcular su potencial y puntaje.

Además, el sistema gestiona el historial de cada sesión mediante una LinkedList, valida los datos de entrada evitando errores de ejecución y persiste los récords históricos de los jugadores en archivos de texto.

## Integrante
- Nombre: Nicolás Máximo Lucero Bruna
- RUT: 22.221.136-0
- Carrera: Ingeniería Civil en Computación e Informática (ICCI)
- Usuario GitHub: @nico-ucn

## Estructura del proyecto
El proyecto sigue la estructura estándar de Eclipse con el código fuente organizado en el paquete taller03:

- src/taller03/
  - Control y Vista:
    - Main.java: Punto de entrada, lectura/escritura de archivos .txt, validación de entradas por consola y navegación de menús.
    - Sistema.java: Lógica de negocio, gestión de colecciones (ArrayList y LinkedList), control de sesión y cálculo de ranking.
  - **Modelo y Registros:**
    - Monstruo.java: Clase abstracta base con atributos comunes y estado de uso en sesión.
    - Zombi.java, Vampiro.java, Momia.java, HombreLobo.java: Subclases concretas con atributos propios e implementación de habilidades.
    - Jugador.java: Representa un jugador registrado y su puntaje máximo histórico.
    - RegistroHistorial.java: Almacena el detalle de cada minijuego jugado en la sesión.
  - **Interfaces y Patrón Visitor:**
    - Mordedor.java, Volador.java, Regenerable.java, Furioso.java: Interfaces de habilidades especiales.
    - VisitorMinijuego.java: Interfaz del patrón Visitor para evaluar cada tipo de monstruo.
    - Minijuego.java: Interfaz que define los metadatos de cada desafío y extiende VisitorMinijuego.
    - CarreraCementerio.java, CazaCalabazas.java, LanzaLapidas.java, SobrevivirAmanecer.java: Implementaciones concretas de los 4 minijuegos.
- Monstruos.txt: Catálogo de monstruos disponibles en la raíz del proyecto.
- Registros.txt: Archivo de persistencia con los récords históricos de los jugadores.
- Diagrama_Clases_UML.pdf: Diagrama de clases completo con herencia, interfaces y relaciones.

## Instrucciones de ejecución y testeo
1. Clonar el repositorio:
   ```bash
   git clone https://github.com/nico-ucn/Taller3_POO.git

2. Importar el proyecto en Eclipse IDE (*File > Open Projects from File System...* o *Import > Existing Projects into Workspace*).
3. Verificar que los archivos `Monstruos.txt` y `Registros.txt` estén ubicados en la carpeta raíz del proyecto (al mismo nivel que `src/`).
4. Ejecutar el archivo `src/taller03/Main.java` (*Run As > Java Application*).
5. Para testear en consola: ingresar un nombre de usuario válido (sin `;` ni vacío) y navegar por las opciones numeradas del menú principal (`1` a `6`) y `0` para volver en los submenús.
