/**
 * Copyright (c) 2026 Melany Castillo Guzman. Todos los derechos reservados.
 * Proyecto Final INF514 - Programacion II Java (UASD).
 */
package com.sakila.ui;

import com.sakila.controllers.ActorController;
import com.sakila.controllers.FilmController;
import com.sakila.models.Actor;
import com.sakila.models.Film;
import com.sakila.reports.ReportService;
import com.sakila.utils.ValidationUtils;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

/**
 * Interfaz de consola principal para gestionar el ORM y reportes de la base de datos Sakila.
 */
public class Main {

    private final ActorController actorController;
    private final FilmController filmController;
    private final ReportService reportService;
    private final Scanner scanner;

    /**
     * Inicializa controladores, servicio de reportes y lector de consola.
     */
    public Main() {
        this.actorController = new ActorController();
        this.filmController = new FilmController();
        this.reportService = new ReportService();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Punto de entrada de la aplicacion de consola.
     *
     * @param args Argumentos de linea de comandos.
     */
    public static void main(String[] args) {
        new Main().run();
    }

    /**
     * Ejecuta el ciclo principal del menu interactivo.
     */
    public void run() {
        System.out.println("=== SAKILA ORM DATA MANAGER (INF514) ===");
        cargarDatosIniciales();

        boolean running = true;
        while (running) {
            imprimirMenuPrincipal();
            String opcion = scanner.nextLine().trim();

            switch (opcion) {
                case "1":
                    listarActores();
                    break;
                case "2":
                    crearActor();
                    break;
                case "3":
                    actualizarActor();
                    break;
                case "4":
                    eliminarActorLogico();
                    break;
                case "5":
                    listarPeliculas();
                    break;
                case "6":
                    crearPelicula();
                    break;
                case "7":
                    eliminarPeliculaLogico();
                    break;
                case "8":
                    mostrarReportesYExportar();
                    break;
                case "0":
                    running = false;
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion invalida. Intenta nuevamente.");
                    break;
            }
        }
        scanner.close();
    }

    /**
     * Sincroniza los datos iniciales desde MySQL hacia los controladores.
     */
    private void cargarDatosIniciales() {
        try {
            actorController.cargarTodos();
            filmController.cargarTodas();
            System.out.println("Datos iniciales sincronizados desde MySQL.");
        } catch (SQLException e) {
            System.out.println("Error al cargar datos iniciales: " + e.getMessage());
        }
    }

    /**
     * Imprime el menu de opciones en consola.
     */
    private void imprimirMenuPrincipal() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Listar actores activos");
        System.out.println("2. Registrar nuevo actor");
        System.out.println("3. Actualizar actor existente");
        System.out.println("4. Dar de baja logica a un actor");
        System.out.println("5. Listar peliculas activas");
        System.out.println("6. Registrar nueva pelicula");
        System.out.println("7. Dar de baja logica a una pelicula");
        System.out.println("8. Reportes (Estadisticas, Aging y Exportar CSV/JSON)");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opcion: ");
    }

    /**
     * Lista todos los actores activos.
     */
    private void listarActores() {
        try {
            List<Actor> actores = actorController.cargarTodos();
            System.out.println("\n--- ACTORES ACTIVOS (" + actores.size() + ") ---");
            actores.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("Error al listar actores: " + e.getMessage());
        }
    }

    /**
     * Solicita datos y registra un nuevo actor previa validacion.
     */
    private void crearActor() {
        System.out.print("Nombre: ");
        String firstName = scanner.nextLine();
        if (!ValidationUtils.isValidPersonName(firstName)) {
            System.out.println("Nombre invalido. Usa solo letras y espacios (2-45 caracteres).");
            return;
        }

        System.out.print("Apellido: ");
        String lastName = scanner.nextLine();
        if (!ValidationUtils.isValidPersonName(lastName)) {
            System.out.println("Apellido invalido. Usa solo letras y espacios (2-45 caracteres).");
            return;
        }

        try {
            Actor creado = actorController.crearActor(firstName, lastName);
            System.out.println("Actor creado: " + creado);
        } catch (SQLException e) {
            System.out.println("Error al crear actor: " + e.getMessage());
        }
    }

    /**
     * Permite actualizar nombre y apellido de un actor existente por ID.
     */
    private void actualizarActor() {
        System.out.print("ID del actor a actualizar: ");
        int id = leerEnteroPositivo();
        if (id <= 0) {
            System.out.println("ID invalido.");
            return;
        }

        try {
            Optional<Actor> opt = actorController.buscarPorId(id);
            if (opt.isEmpty()) {
                System.out.println("No existe un actor con ID " + id);
                return;
            }

            System.out.print("Nuevo nombre: ");
            String firstName = scanner.nextLine();
            if (!ValidationUtils.isValidPersonName(firstName)) {
                System.out.println("Nombre invalido.");
                return;
            }

            System.out.print("Nuevo apellido: ");
            String lastName = scanner.nextLine();
            if (!ValidationUtils.isValidPersonName(lastName)) {
                System.out.println("Apellido invalido.");
                return;
            }

            Actor actor = opt.get();
            actor.setFirstName(firstName.trim().toUpperCase());
            actor.setLastName(lastName.trim().toUpperCase());

            if (actorController.actualizarActor(actor)) {
                System.out.println("Actor actualizado correctamente.");
            } else {
                System.out.println("No se pudo actualizar el actor.");
            }
        } catch (SQLException e) {
            System.out.println("Error al actualizar actor: " + e.getMessage());
        }
    }

    /**
     * Marca como inactivo a un actor por ID.
     */
    private void eliminarActorLogico() {
        System.out.print("ID del actor a desactivar: ");
        int id = leerEnteroPositivo();
        if (id <= 0) {
            System.out.println("ID invalido.");
            return;
        }

        try {
            Optional<Actor> encontrado = actorController.buscarPorId(id);
            if (encontrado.isEmpty()) {
                System.out.println("No existe un actor con ID " + id);
                return;
            }
            if (actorController.eliminarLogico(id)) {
                System.out.println("Baja logica aplicada al actor ID " + id);
            } else {
                System.out.println("No se pudo desactivar el actor.");
            }
        } catch (SQLException e) {
            System.out.println("Error en baja logica de actor: " + e.getMessage());
        }
    }

    /**
     * Lista todas las peliculas activas.
     */
    private void listarPeliculas() {
        try {
            List<Film> peliculas = filmController.cargarTodas();
            System.out.println("\n--- PELICULAS ACTIVAS (" + peliculas.size() + ") ---");
            peliculas.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("Error al listar peliculas: " + e.getMessage());
        }
    }

    /**
     * Solicita datos y registra una nueva pelicula con su idioma agregado.
     */
    private void crearPelicula() {
        System.out.print("Titulo: ");
        String title = scanner.nextLine();
        if (!ValidationUtils.isValidTitle(title)) {
            System.out.println("Titulo invalido.");
            return;
        }

        System.out.print("Descripcion breve: ");
        String description = scanner.nextLine().trim();

        System.out.print("Ano de estreno (o Enter para omitir): ");
        String yearInput = scanner.nextLine().trim();
        Integer releaseYear = null;
        if (!yearInput.isEmpty()) {
            try {
                releaseYear = Integer.parseInt(yearInput);
                if (!ValidationUtils.isValidReleaseYear(releaseYear)) {
                    System.out.println("Ano fuera de rango valido.");
                    return;
                }
            } catch (NumberFormatException e) {
                System.out.println("El ano debe ser un numero entero.");
                return;
            }
        }

        System.out.print("ID de idioma (1 = English en Sakila): ");
        int languageId = leerEnteroPositivo();
        if (languageId <= 0) {
            System.out.println("ID de idioma invalido.");
            return;
        }

        try {
            Film creada = filmController.crearPelicula(title, description, releaseYear, languageId);
            System.out.println("Pelicula creada: " + creada);
        } catch (SQLException e) {
            System.out.println("Error al crear pelicula: " + e.getMessage());
        }
    }

    /**
     * Marca como inactiva una pelicula por ID.
     */
    private void eliminarPeliculaLogico() {
        System.out.print("ID de la pelicula a desactivar: ");
        int id = leerEnteroPositivo();
        if (id <= 0) {
            System.out.println("ID invalido.");
            return;
        }

        try {
            if (filmController.eliminarLogico(id)) {
                System.out.println("Baja logica aplicada a la pelicula ID " + id);
            } else {
                System.out.println("No se encontro la pelicula con ID " + id);
            }
        } catch (SQLException e) {
            System.out.println("Error en baja logica de pelicula: " + e.getMessage());
        }
    }

    /**
     * Muestra estadisticas, aging y exporta archivos CSV y JSON.
     */
    private void mostrarReportesYExportar() {
        List<Film> peliculas = filmController.obtenerListaEnMemoria();
        List<Actor> actores = actorController.obtenerListaEnMemoria();

        System.out.println("\n" + reportService.generarEstadisticasPeliculas(peliculas));

        System.out.println("--- AGING DE PELICULAS ---");
        Map<String, Integer> aging = reportService.calcularAgingPeliculas(peliculas);
        aging.forEach((rango, cantidad) -> System.out.println(rango + ": " + cantidad));

        try {
            Path csvPath = Paths.get("actores_sakila.csv");
            Path jsonPath = Paths.get("peliculas_sakila.json");
            reportService.exportarActoresCsv(actores, csvPath);
            reportService.exportarPeliculasJson(peliculas, jsonPath);
            System.out.println("\nArchivos exportados correctamente:");
            System.out.println("- CSV:  " + csvPath.toAbsolutePath());
            System.out.println("- JSON: " + jsonPath.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error al exportar archivos: " + e.getMessage());
        }
    }

    /**
     * Lee un entero positivo desde consola.
     *
     * @return Entero positivo o {@code -1} si es invalido.
     */
    private int leerEnteroPositivo() {
        String raw = scanner.nextLine().trim();
        try {
            int val = Integer.parseInt(raw);
            return ValidationUtils.isPositiveInt(val) ? val : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}