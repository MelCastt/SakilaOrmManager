/**
 * Copyright (c) 2026 Melany Castillo Guzman. Todos los derechos reservados.
 * Proyecto Final INF514 - Programacion II Java (UASD).
 */

package com.sakila.reports;

import com.sakila.models.Actor;
import com.sakila.models.Film;
import java.io.BufferedWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class ReportService {

  
    public String generarEstadisticasPeliculas(List<Film> films) {
        if (films == null || films.isEmpty()) {
            return "No hay peliculas activas para generar estadisticas.";
        }

        int total = films.size();
        BigDecimal sumaTarifas = BigDecimal.ZERO;
        int conteoTarifas = 0;

        for (Film f : films) {
            if (f.getRentalRate() != null) {
                sumaTarifas = sumaTarifas.add(f.getRentalRate());
                conteoTarifas++;
            }
        }

        BigDecimal promedioTarifa = conteoTarifas > 0
                ? sumaTarifas.divide(BigDecimal.valueOf(conteoTarifas), 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        return "--- ESTADISTICAS DE PELICULAS ---\n"
                + "Total de peliculas activas: " + total + "\n"
                + "Tarifa promedio de renta: $" + promedioTarifa + "\n";
    }


    public Map<String, Integer> calcularAgingPeliculas(List<Film> films) {
        Map<String, Integer> buckets = new LinkedHashMap<>();
        buckets.put("0-5 anos (Recientes)", 0);
        buckets.put("6-15 anos (Intermedios)", 0);
        buckets.put("16-25 anos (Catalogo clasico)", 0);
        buckets.put("26+ anos / Sin ano (Historico)", 0);

        if (films == null) {
            return buckets;
        }

        int currentYear = LocalDate.now().getYear();
        for (Film f : films) {
            Integer releaseYear = f.getReleaseYear();
            String bucketKey;
            if (releaseYear == null) {
                bucketKey = "26+ anos / Sin ano (Historico)";
            } else {
                int age = Math.max(0, currentYear - releaseYear);
                if (age <= 5) {
                    bucketKey = "0-5 anos (Recientes)";
                } else if (age <= 15) {
                    bucketKey = "6-15 anos (Intermedios)";
                } else if (age <= 25) {
                    bucketKey = "16-25 anos (Catalogo clasico)";
                } else {
                    bucketKey = "26+ anos / Sin ano (Historico)";
                }
            }
            buckets.put(bucketKey, buckets.get(bucketKey) + 1);
        }
        return buckets;
    }


    public Map<String, BigDecimal> calcularResumenMontos(List<BigDecimal> montos) {
        Map<String, BigDecimal> resumen = new LinkedHashMap<>();
        BigDecimal suma = BigDecimal.ZERO;
        int cantidad = 0;

        if (montos != null) {
            for (BigDecimal monto : montos) {
                if (monto != null) {
                    suma = suma.add(monto);
                    cantidad++;
                }
            }
        }

        BigDecimal promedio = cantidad > 0
                ? suma.divide(BigDecimal.valueOf(cantidad), 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        resumen.put("cantidad", BigDecimal.valueOf(cantidad));
        resumen.put("total", suma.setScale(2, RoundingMode.HALF_UP));
        resumen.put("promedio", promedio);
        return resumen;
    }


    public void imprimirListadoGenerico(String titulo, List<?> items) {
        System.out.println("=== " + titulo + " ===");
        if (items == null || items.isEmpty()) {
            System.out.println("Sin registros para mostrar.");
            return;
        }
        for (Object item : items) {
            System.out.println(item);
        }
    }

  
    public void exportarActoresCsv(List<Actor> actors, Path outputPath) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(outputPath, StandardCharsets.UTF_8)) {
            writer.write("actor_id,first_name,last_name,active");
            writer.newLine();
            if (actors != null) {
                for (Actor a : actors) {
                    writer.write(a.getActorId() + ","
                            + escapeCsv(a.getFirstName()) + ","
                            + escapeCsv(a.getLastName()) + ","
                            + a.isActive());
                    writer.newLine();
                }
            }
        }
    }


    public void exportarPeliculasJson(List<Film> films, Path outputPath) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        if (films != null) {
            for (int i = 0; i < films.size(); i++) {
                Film f = films.get(i);
                String lang = (f.getLanguage() != null && f.getLanguage().getName() != null)
                        ? escapeJson(f.getLanguage().getName())
                        : "";
                sb.append("  {\n");
                sb.append("    \"filmId\": ").append(f.getFilmId()).append(",\n");
                sb.append("    \"title\": \"").append(escapeJson(f.getTitle())).append("\",\n");
                sb.append("    \"releaseYear\": ").append(f.getReleaseYear()).append(",\n");
                sb.append("    \"language\": \"").append(lang).append("\",\n");
                sb.append("    \"active\": ").append(f.isActive()).append("\n");
                sb.append("  }");
                if (i < films.size() - 1) {
                    sb.append(",");
                }
                sb.append("\n");
            }
        }
        sb.append("]\n");
        Files.writeString(outputPath, sb.toString(), StandardCharsets.UTF_8);
    }


    private String escapeCsv(String value) {
        if (value == null) {
            return "";
        }
        String escaped = value.replace("\"", "\"\"");
        return "\"" + escaped + "\"";
    }


    private String escapeJson(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}