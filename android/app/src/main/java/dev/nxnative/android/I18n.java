package dev.nxnative.android;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Automatic English / Spanish localization following the Android system locale.
 * Works across both custom Valhall code ({@link #t(String, String)}) and upstream UI trees ({@link #localizeTree(View)}).
 */
public final class I18n {
    private I18n() {}

    public static boolean isEs() {
        return "es".equalsIgnoreCase(Locale.getDefault().getLanguage());
    }

    public static String t(String en, String es) {
        return isEs() ? es : en;
    }

    private static final Map<String, String> ES;
    static {
        Map<String, String> m = new HashMap<>();

        // Home & Library
        m.put("Find", "Buscar");
        m.put("Sort", "Ordenar");
        m.put("View", "Vista");
        m.put("FAQ", "Ayuda");
        m.put("Settings", "Ajustes");
        m.put("Continue", "Continuar");
        m.put("Ready", "Listo");
        m.put("Not Supported Yet", "Aún no compatible");
        m.put("Play", "Jugar");
        m.put("Game page", "Ficha del juego");
        m.put("Played today", "Jugado hoy");
        m.put("Played yesterday", "Jugado ayer");
        m.put("Not played", "Sin jugar");
        m.put("Build needed", "Requiere preparación");
        m.put("Allow file access", "Permitir acceso a archivos");
        m.put("Allow", "Permitir");
        m.put("Add your game", "Añade tu juego");
        m.put("Grid", "Cuadrícula");
        m.put("Row", "Fila");
        m.put("Compact", "Compacta");
        m.put("Covers", "Carátulas");
        m.put("Console (Big Picture)", "Consola (Big Picture)");

        // Settings sidebar & section titles
        m.put("Library", "Biblioteca");
        m.put("Console", "Consola");
        m.put("Graphics", "Gráficos");
        m.put("Controls", "Controles");
        m.put("Screens", "Pantallas");
        m.put("Users", "Usuarios");
        m.put("App", "Aplicación");
        m.put("Help", "Ayuda");
        m.put("Developer", "Desarrollador");
        m.put("About", "Acerca de");

        // Section subtitles
        m.put("Where the app finds your games, the space they take and the time you played.",
                "Dónde busca la app tus juegos, el espacio que ocupan y tu tiempo de juego.");
        m.put("What games find on a console of their own: its keys, its firmware and its clock.",
                "Lo que los juegos ven en su consola: sus claves, su firmware y su reloj.");
        m.put("For every game. A game's own settings come first.",
                "Para todos los juegos. Los ajustes propios de cada juego tienen prioridad.");
        m.put("What each screen shows, where the companion goes, and when the screen stays on.",
                "Qué muestra cada pantalla, dónde va la pantalla secundaria y cuándo permanece encendida.");
        m.put("Who plays, and the Miis and amiibo games can use.",
                "Quién juega, y los Miis y amiibos disponibles para los juegos.");
        m.put("How the app looks and feels, its pop-ups, its in-game panel, and its updates.",
                "Cómo luce y se comporta la app, sus avisos, el menú en juego y sus actualizaciones.");
        m.put("Checks for this device, the log, and answers to common questions.",
                "Comprobaciones de este dispositivo, registros y respuestas a preguntas frecuentes.");
        m.put("For testing and for adb. Leave these as they are unless you were asked to change one.",
                "Para pruebas y adb. Déjalos tal como están salvo que necesites depurar algo concreto.");
        m.put("The app, the games in it and the people who made it.",
                "La aplicación, los juegos incluidos y quienes la hicieron posible.");

        // Group labels
        m.put("Folders", "Carpetas");
        m.put("Builds", "Compilaciones");
        m.put("Space", "Espacio");
        m.put("Play time", "Tiempo de juego");
        m.put("Keys and firmware", "Claves y firmware");
        m.put("Clock", "Reloj");
        m.put("Driver", "Controlador");
        m.put("Picture", "Imagen");
        m.put("Speed", "Rendimiento");
        m.put("Buttons", "Botones");
        m.put("Touch", "Táctil");
        m.put("Controller", "Mando");
        m.put("Second screen", "Segunda pantalla");
        m.put("Companion", "Pantalla secundaria");
        m.put("TV", "TV y monitores");
        m.put("Display", "Pantalla");
        m.put("Look", "Apariencia");
        m.put("Feel", "Sensación");
        m.put("Pop-ups", "Avisos");
        m.put("In-game panel", "Panel en juego");
        m.put("Updates", "Actualizaciones");
        m.put("Extras", "Extras");
        m.put("Checks", "Comprobaciones");
        m.put("Questions and logs", "Preguntas y registros");
        m.put("Testing", "Pruebas");
        m.put("More", "Más");

        // Settings rows
        m.put("Game folder", "Carpeta de juegos");
        m.put("Update and DLC folder", "Carpeta de updates y DLC");
        m.put("Build folder", "Carpeta de compilaciones");
        m.put("Frontend pictures", "Imágenes de frontend");
        m.put("Frontend folder", "Carpeta de frontend");
        m.put("Add folder", "Añadir carpeta");
        m.put("Rescan", "Volver a escanear");
        m.put("Only while charging", "Solo mientras carga");
        m.put("Overnight", "Durante la noche");
        m.put("Load NSP / XCI directly", "Cargar NSP / XCI directamente");
        m.put("Free up space", "Liberar espacio");
        m.put("Storage", "Almacenamiento");
        m.put("Played", "Jugado");
        m.put("Keys", "Claves");
        m.put("Firmware", "Firmware");
        m.put("Time of day", "Hora del día");
        m.put("GPU driver", "Controlador GPU");
        m.put("SoC Auto-Optimization", "Auto-optimización por SoC");
        m.put("Console mode", "Modo consola");
        m.put("Resolution", "Resolución");
        m.put("Resolution scale", "Escala de resolución");
        m.put("Upscaler", "Escalador");
        m.put("FSR sharpness", "Nitidez FSR");
        m.put("CRT filter", "Filtro CRT");
        m.put("Dynamic resolution", "Resolución dinámica");
        m.put("Frame rate cap", "Límite de FPS");
        m.put("Frame generation", "Generación de fotogramas");
        m.put("Use fast cores", "Usar núcleos rápidos");
        m.put("Overlay", "Superposición (Overlay)");
        m.put("Button mapping", "Mapeo de botones");
        m.put("On-screen controls", "Controles en pantalla");
        m.put("Show / hide button", "Botón mostrar / ocultar");
        m.put("Controller: in-game panel", "Mando: panel en juego");
        m.put("Quick menu button", "Botón de menú rápido");
        m.put("Rumble", "Vibración");
        m.put("Bottom screen", "Pantalla inferior");
        m.put("Games without a companion", "Juegos sin pantalla secundaria");
        m.put("Swap screens", "Intercambiar pantallas");
        m.put("Companion beside the game", "Secundaria junto al juego");
        m.put("Companion on a TV", "Secundaria en TV");
        m.put("Dual-screen companions", "Pantallas dobles");
        m.put("TV and monitors", "TV y monitores");
        m.put("Screen rotation", "Rotación de pantalla");
        m.put("Keep the screen on while preparing", "Mantener pantalla encendida al preparar");
        m.put("Home view", "Vista de inicio");
        m.put("Theme", "Tema");
        m.put("Haptics", "Háptica");
        m.put("Motion", "Animaciones");
        m.put("Sounds", "Sonidos");
        m.put("App update", "Actualización de la app");
        m.put("Check for updates", "Buscar actualizaciones");
        m.put("Experimental channel", "Canal experimental");
        m.put("Changelog", "Notas de versión");
        m.put("Build kits", "Kits de compilación");
        m.put("Mod kits", "Kits de mods");
        m.put("Play with other apps' sound", "Mezclar con sonido de otras apps");
        m.put("Readiness check", "Comprobación del dispositivo");
        m.put("Graphics self-test", "Autoprueba gráfica");
        m.put("Questions and answers", "Preguntas y respuestas");
        m.put("Share log", "Compartir registro");
        m.put("Advanced", "Avanzado");
        m.put("Tester settings", "Ajustes de prueba");
        m.put("ADB control (debug)", "Control ADB (depuración)");
        m.put("Developer view", "Vista de desarrollador");

        // Common values & buttons
        m.put("System", "Sistema");
        m.put("Handheld", "Portátil");
        m.put("Docked", "Sobremesa");
        m.put("Off", "Desactivado");
        m.put("On", "Activado");
        m.put("Default", "Por defecto");
        m.put("Cancel", "Cancelar");
        m.put("Close", "Cerrar");
        m.put("Done", "Listo");
        m.put("Back", "Atrás");
        m.put("Overview", "Resumen");
        m.put("Games", "Juegos");
        m.put("Credits", "Créditos");
        m.put("Licenses", "Licencias");

        // Common descriptions
        m.put("Controllers", "Mandos");
        m.put("CONTROLLERS", "MANDOS");
        m.put("ON-SCREEN CONTROLS", "CONTROLES EN PANTALLA");
        m.put("Opacity", "Opacidad");
        m.put("Size", "Tamaño");
        m.put("Vibrate on press", "Vibrar al pulsar");
        m.put("Show the log over the game", "Mostrar registro sobre el juego");
        m.put("Show / hide button (top centre)", "Botón mostrar / ocultar (arriba al centro)");
        m.put("Auto", "Auto");
        m.put("Frame rate", "Tasa de FPS");
        m.put("Sharpness", "Nitidez");
        m.put("Menu layout", "Diseño del menú");
        m.put("Text size", "Tamaño de texto");
        m.put("Panel size", "Tamaño del panel");
        m.put("Off. Tap for soft sounds on each step, choice and Play, here and in the in-game menus.",
                "Desactivado. Toca para activar sonidos suaves en menús y botones.");
        m.put("Docked: the TV picture, up to 1080p", "Sobremesa: salida de TV, hasta 1080p");
        m.put("Handheld: up to 720p, lighter on the GPU", "Portátil: hasta 720p, más ligero para la GPU");
        m.put("Changes now, as when a Switch leaves its dock, and is kept for this game. A game may take the new picture size only at its next scene, or at its next start.",
                "Cambia al instante y se guarda para este juego. Algunos juegos aplican el tamaño en la siguiente escena o al reiniciar.");
        m.put("Game owned", "Propio del juego");
        m.put("Motion sensitivity", "Sensibilidad de movimiento");
        m.put("Panel", "Panel");
        m.put("Next start", "Próximo inicio");

        // Game Page (GameSettings & GameAreas)
        m.put("Window", "Ventana");
        m.put("3D scene", "Escena 3D");
        m.put("Upscaling quality", "Calidad de escalado");
        m.put("Graphics quality", "Calidad gráfica");
        m.put("Motion clarity", "Claridad de movimiento");
        m.put("Aspect ratio", "Relación de aspecto");
        m.put("Hold 60 fps", "Mantener 60 fps");
        m.put("Full game speed", "Velocidad completa");
        m.put("Full vegetation", "Vegetación completa");
        m.put("Hidden layers off", "Ocultar capas ocultas");
        m.put("Game language", "Idioma del juego");
        m.put("GPU timing", "Tiempos de GPU");
        m.put("Instanced draws", "Dibujos instanciados");
        m.put("Classic render passes", "Render passes clásicos");
        m.put("Background pipelines", "Pipelines en segundo plano");
        m.put("RAM saver", "Ahorro de RAM");
        m.put("Pause on return", "Pausar al volver");
        m.put("Advanced switches", "Parámetros avanzados");
        m.put("Extra environment", "Variables extra");
        m.put("Reset to defaults", "Restablecer valores");
        m.put("The controller, or the phone without one", "En el mando, o en el dispositivo si no hay mando");
        m.put("No rumble", "Sin vibración");
        m.put("Saves & Files", "Partidas y archivos");
        m.put("Mods & Cheats", "Mods y trucos");
        m.put("Game options", "Opciones del juego");
        m.put("Saves", "Partidas");
        m.put("Files", "Archivos");
        m.put("Build", "Compilación");
        m.put("Prepare", "Preparar");
        m.put("Prepare again", "Volver a preparar");
        m.put("Preparing", "Preparando");
        m.put("Pack", "Paquete");
        m.put("Export pack…", "Exportar pack…");
        m.put("Import pack…", "Importar pack…");
        m.put("On this device", "En este dispositivo");
        m.put("Add to home screen", "Añadir al inicio");
        m.put("Share log…", "Compartir registro…");
        m.put("Share build log", "Compartir registro de build");
        m.put("Back up saves", "Respaldar partidas");
        m.put("Restore saves", "Restaurar partidas");
        m.put("Import save", "Importar partida");
        m.put("Copy to another user", "Copiar a otro usuario");
        m.put("Delete save data", "Borrar partida guardada");
        m.put("Back up", "Respaldar");
        m.put("Restore", "Restaurar");
        m.put("None", "Ninguno");
        m.put("How the game is drawn and how fast it runs. What is not set here follows Settings.",
                "Cómo se renderiza el juego y a qué velocidad corre. Lo no configurado aquí sigue Ajustes.");
        m.put("Cheats and mods you added from this device. A cheat works at once in the game, a mod from its next start.",
                "Trucos y mods añadidos en este dispositivo. Los trucos aplican al instante; los mods al reiniciar.");
        m.put("The game's saves: back one up, bring one back, or give it to another user.",
                "Las partidas guardadas del juego: respaldar, restaurar o copiar a otro usuario.");
        m.put("The game's own switches and its language. Most apply from the next start.",
                "Opciones propias del juego y su idioma. La mayoría aplica al próximo inicio.");
        m.put("Rumble, buttons and motion for this game. What is not set here follows Settings.",
                "Vibración, botones y giroscopio para este juego. Lo no configurado sigue Ajustes.");
        m.put("Makes the game from your files: the base, its update and DLC, where it goes and how long it takes.",
                "Prepara el juego desde tus archivos: base, update y DLC, ruta y progreso.");
        m.put("The game's files, its pack, its folders and its shortcut.",
                "Archivos del juego, su pack, carpetas y acceso directo.");
        m.put("Your play time, the newest log for a bug report, and the game's details.",
                "Tiempo de juego, el último registro para reportes y detalles del juego.");
        m.put("For testing and troubleshooting. Each switch starts at Auto.",
                "Para pruebas y diagnóstico. Cada parámetro empieza en Auto.");
        m.put("Build all", "Preparar todo");
        m.put("1x (the game's own)", "1x (nativo del juego)");
        m.put("The game's own", "Propia del juego");
        m.put("Not in this build", "No disponible en esta versión");
        m.put("The size the game's picture is drawn at. Above 1x is sharper and heavier, below 1x is lighter. From the next start.",
                "Resolución interna de renderizado. Más de 1x es más nítido pero exige más; menos de 1x es más ligero. Aplica al próximo inicio.");
        m.put("System: follows Android's touch feedback setting. Tap to turn the app's own haptics off.",
                "Sistema: sigue la respuesta táctil de Android. Toca para desactivar la vibración de la app.");
        m.put("System: follows Android's animation setting. Tap for reduced motion (fades and progress only).",
                "Sistema: sigue las animaciones de Android. Toca para reducir el movimiento.");
        m.put("Off. Tap for soft sounds on each step, choice and Play, here and in the in-game menu.",
                "Desactivado. Toca para activar sonidos suaves en menús y botones.");
        m.put("On. Tap to turn the app's own sounds off.",
                "Activado. Toca para silenciar los sonidos de la app.");
        m.put("Games, updates and DLC, builds, frontend pictures, or frontend. As many as you like.",
                "Juegos, updates y DLC, compilaciones o imágenes. Tantas carpetas como quieras.");
        m.put("A game's own settings (tap its tile) override these.",
                "Los ajustes propios de cada juego tienen prioridad sobre estos.");
        m.put("Menu settings", "Ajustes del menú");
        m.put("Cheats", "Trucos");
        m.put("Mods", "Mods");
        m.put("Layout", "Diseño");
        m.put("Performance", "Rendimiento");
        m.put("Players", "Jugadores");
        m.put("Audio", "Audio");
        m.put("Menu", "Menú");
        m.put("All off", "Desactivar todo");
        m.put("Resume", "Reanudar");
        m.put("Pause", "Pausar");
        m.put("Save", "Guardar");
        m.put("Screenshot", "Captura");
        m.put("Game", "Juego");
        m.put("Keeps the busiest threads off the small cores", "Mantiene los hilos más exigentes fuera de los núcleos pequeños");
        m.put("On the controller, or the phone without one", "En el mando, o en el dispositivo si no hay mando");
        m.put("Game, pack and save folders", "Carpetas de juegos, packs y partidas guardadas");
        m.put("Reads the folders again", "Vuelve a leer las carpetas");
        m.put("Can this phone run your games?", "¿Puede este dispositivo ejecutar tus juegos?");
        m.put("Needs no game", "No necesita ningún juego");
        m.put("The newest log", "El registro más reciente");
        m.put("Search every switch; each starts at Auto", "Buscar cualquier parámetro; todos empiezan en Auto");
        m.put("Building, playing, updating and what to try when something fails (opens the browser)",
                "Compilación, juego, actualizaciones y qué probar si algo falla (abre el navegador)");

        // Home, Builds, GamePage, Drivers (Valhall 2.0.0 Spanish polish)
        m.put("Building", "Preparando");
        m.put("in progress", "en progreso");
        m.put("Open Builds", "Ver compilaciones");
        m.put("Builds", "Compilaciones");
        m.put("Now", "Ahora");
        m.put("History", "Historial");
        m.put("Prepare all", "Preparar todo");
        m.put("TODAY", "HOY");
        m.put("YESTERDAY", "AYER");
        m.put("Build stopped", "Compilación detenida");
        m.put("File gone", "Archivo no encontrado");
        m.put("Wrong version", "Versión incompatible");
        m.put("Open", "Abrir");
        m.put("Details", "Detalles");
        m.put("Stop", "Detener");
        m.put("Stop build", "Detener");
        m.put("Screens off", "Apagar pantallas");
        m.put("Remove from queue", "Quitar de la cola");
        m.put("Shader update", "Actualización de shaders");
        m.put("Shader update available", "Actualización de shaders disponible");
        m.put("Later", "Más tarde");
        m.put("Optional", "Opcional");
        m.put("Built", "Preparado");
        m.put("Add cheats or mods from this device", "Añade trucos o mods desde este dispositivo");
        m.put("Back up, restore and import", "Respaldar, restaurar e importar");
        m.put("Off for this game", "Desactivado en este juego");
        m.put("Pack, folders and shortcut", "Pack, carpetas y acceso directo");
        m.put("Share log, title ID and folders", "Compartir log, Title ID y carpetas");
        m.put("Play together on this Wi-Fi", "Juega en red local por Wi-Fi");
        m.put("For testing and troubleshooting. Each switch starts at Auto.",
                "Para pruebas y diagnóstico. Todos los parámetros empiezan en Auto.");
        m.put("Your play time, the newest log for a bug report, and the game's details.",
                "Tu tiempo de juego, el registro más reciente y los detalles del juego.");
        m.put("The game's files, its pack, its folders and its shortcut.",
                "Archivos del juego, su pack, carpetas y acceso directo.");
        m.put("Makes the game from your files: the base, its update and DLC, where it goes and how long it takes.",
                "Prepara el juego desde tus archivos: base, update y DLC, ruta y progreso.");
        m.put("The second screen's page made for this game, and what that screen shows while it runs.",
                "Página de la pantalla secundaria para este juego y qué muestra al ejecutarse.");
        m.put("Your amiibo and every one this game uses: what each does here, the game's data on it, and Import.",
                "Tus amiibos y los compatibles con este juego: uso, datos guardados e importación.");
        m.put("Rumble, buttons and motion for this game. What is not set here follows Settings.",
                "Vibración, botones y giroscopio para este juego. Lo no ajustado sigue los ajustes globales.");
        m.put("The game's own switches and its language. Most apply from the next start.",
                "Opciones internas e idioma del juego. La mayoría aplican en el próximo inicio.");
        m.put("Where the game runs best on your device, and every switch that changes its graphics.",
                "Perfil de rendimiento en tu dispositivo y parámetros gráficos.");
        m.put("GPU driver", "Controlador GPU");
        m.put("ON THIS PHONE", "EN ESTE DISPOSITIVO");
        m.put("On this phone", "En este dispositivo");
        m.put("ADD A DRIVER", "AÑADIR CONTROLADOR");
        m.put("Add a driver", "Añadir controlador");
        m.put("Remove", "Quitar");
        m.put("Remove driver", "Quitar controlador");
        m.put("Default (System)", "Predeterminado (Sistema)");
        m.put("System", "Sistema");
        m.put("The phone's own driver.", "Controlador integrado del dispositivo.");
        m.put("Follow the recommendation for this game or the app default.",
                "Usa la recomendación para este juego o el valor global.");
        m.put("System is the phone's own driver. A custom one can make a game run faster or look right, and another game worse. Your choice applies to games using the app default.",
                "Sistema es el controlador integrado del dispositivo. Uno personalizado puede mejorar el rendimiento o corregir gráficos en algunos juegos. Esta opción aplica a juegos que usen el ajuste predeterminado.");
        m.put("System is the phone's own driver. A custom one can make a game run faster or look right, and another game worse. Your choice applies to this game on its next start.",
                "Sistema es el controlador integrado del dispositivo. Uno personalizado puede mejorar el rendimiento o corregir gráficos en algunos juegos. Aplica al próximo inicio.");
        m.put("A new build starts only while the phone charges",
                "Las nuevas compilaciones solo inician mientras el dispositivo carga");
        m.put("Only while charging", "Solo mientras carga");
        m.put("Overlay", "Overlay en juego");
        m.put("In-game overlay", "Overlay en juego");
        m.put("Use another ZIP", "Usar otro ZIP");
        m.put("Select a ZIP from storage", "Seleccionar ZIP del almacenamiento");
        m.put("Add drivers from a ZIP", "Añadir driver desde ZIP");
        m.put("Try again", "Reintentar");
        m.put("Less than a minute", "Menos de un minuto");

        ES = Collections.unmodifiableMap(m);
    }

    public static CharSequence tr(CharSequence s) {
        if (!isEs() || s == null || s.length() == 0) return s;
        String raw = s.toString();
        String exact = ES.get(raw);
        if (exact != null) return exact;

        if (raw.startsWith("All ")) return "Todos " + raw.substring(4);
        if (raw.startsWith("Ready ")) return "Listos " + raw.substring(6);
        if (raw.startsWith("Building ")) return "Preparando " + raw.substring(9);
        if (raw.startsWith("Not Supported Yet ")) return "Aún no compatibles " + raw.substring(18);
        if (raw.startsWith("Build needed ")) return "Requiere preparación " + raw.substring(13);
        if (raw.startsWith("System · ")) return "Sistema · " + raw.substring(9);
        if (raw.startsWith("Player ")) return "Jugador " + raw.substring(7).replace("none (automatic)", "ninguno (automático)");
        if (raw.startsWith("On · ")) return "Activado · " + raw.substring(5);
        if (raw.startsWith("Off · ")) return "Desactivado · " + raw.substring(6);
        if (raw.startsWith("The phone's own driver for its ")) return "Controlador integrado para " + raw.substring(31);
        if (raw.startsWith("This phone's GPU is ")) {
            return raw.replace("This phone's GPU is ", "La GPU de este dispositivo es ")
                    .replace("Check each release's supported GPUs.", "Comprueba las GPUs compatibles en cada lanzamiento.")
                    .replace("Look for drivers made for Adreno ", "Busca controladores para Adreno ");
        }
        if (raw.startsWith("Ready, in about ")) return "Listo, en aprox. " + raw.substring(16);
        if (raw.equals("1 switch on")) return "1 ajuste activo";
        if (raw.endsWith(" switches on")) return raw.substring(0, raw.length() - 12) + " ajustes activos";
        if (raw.endsWith(" ready") && raw.contains(" of ")) {
            return raw.replace(" of ", " de ").replace(" ready", " listos");
        }
        if (raw.contains("Less than a minute")) {
            return raw.replace("Less than a minute", "Menos de un minuto");
        }
        if (raw.contains(" | last ") || raw.contains("last ")) {
            raw = raw.replace("last ", "últ. vez ");
            return raw;
        }
        if (raw.contains("Building") && raw.contains("in progress")) {
            return raw.replace("Building", "Preparando").replace("in progress", "en progreso");
        }
        if (raw.startsWith("Played ") && raw.endsWith(" days ago")) {
            return "Jugado hace " + raw.substring(7, raw.length() - 9) + " días";
        }
        return s;
    }

    public static void localizeTree(View root) {
        if (!isEs() || root == null) return;
        if (root instanceof TextView) {
            TextView tv = (TextView) root;
            CharSequence cur = tv.getText();
            CharSequence next = tr(cur);
            if (next != null && !next.equals(cur)) tv.setText(next);
            CharSequence cd = tv.getContentDescription();
            if (cd != null) {
                CharSequence ncd = tr(cd);
                if (ncd != null && !ncd.equals(cd)) tv.setContentDescription(ncd);
            }
            return;
        }
        if (root instanceof ViewGroup) {
            ViewGroup vg = (ViewGroup) root;
            for (int i = 0; i < vg.getChildCount(); i++) {
                localizeTree(vg.getChildAt(i));
            }
        }
    }
}
