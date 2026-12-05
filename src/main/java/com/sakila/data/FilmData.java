/**
 * Copyright (c) 2026 Melany Castillo Guzman. Todos los derechos reservados.
 * Proyecto Final INF514 - Programacion II Java (UASD).
 */
package com.sakila.data;

import com.sakila.models.Film;
import com.sakila.models.Language;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;

public final class FilmData extends DataContext<Film, Integer> {

    private static final String BASE_SELECT =
            "SELECT f.film_id, f.title, f.description, f.release_year, "
            + "f.rental_duration, f.rental_rate, f.replacement_cost, f.rating, "
            + "f.active, f.last_update, l.language_id, l.name AS language_name "
            + "FROM film f "
            + "INNER JOIN language l ON f.language_id = l.language_id ";
    private static final String SELECT_ALL = BASE_SELECT + "WHERE f.active = 1 ORDER BY f.film_id";
    private static final String SELECT_BY_ID = BASE_SELECT + "WHERE f.film_id = ?";
    private static final String INSERT_SQL =
            "INSERT INTO film (title, description, release_year, rental_duration, "
            + "rental_rate, replacement_cost, rating, language_id, active) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String UPDATE_SQL =
            "UPDATE film SET title = ?, description = ?, release_year = ?, "
            + "rental_duration = ?, rental_rate = ?, replacement_cost = ?, "
            + "rating = ?, language_id = ?, active = ? WHERE film_id = ?";
    private static final String DELETE_SQL =
            "UPDATE film SET active = 0 WHERE film_id = ?";

   
    @Override
    protected Film mapRow(ResultSet rs) throws SQLException {
        Language language = new Language();
        language.setLanguageId(rs.getInt("language_id"));
        language.setName(rs.getString("language_name"));

        Film film = new Film();
        film.setFilmId(rs.getInt("film_id"));
        film.setTitle(rs.getString("title"));
        film.setDescription(rs.getString("description"));

        int year = rs.getInt("release_year");
        if (!rs.wasNull()) {
            film.setReleaseYear(year);
        }

        film.setRentalDuration(rs.getInt("rental_duration"));
        film.setRentalRate(rs.getBigDecimal("rental_rate"));
        film.setReplacementCost(rs.getBigDecimal("replacement_cost"));
        film.setRating(rs.getString("rating"));
        film.setActive(rs.getBoolean("active"));

        Timestamp ts = rs.getTimestamp("last_update");
        if (ts != null) {
            film.setLastUpdate(ts.toLocalDateTime());
        }

        film.setLanguage(language);
        return film;
    }

  
    @Override
    protected String getSelectAllSql() {
        return SELECT_ALL;
    }

   
    @Override
    protected String getSelectByIdSql() {
        return SELECT_BY_ID;
    }

  
    @Override
    protected String getInsertSql() {
        return INSERT_SQL;
    }

   
    @Override
    protected String getUpdateSql() {
        return UPDATE_SQL;
    }


    @Override
    protected String getDeleteSql() {
        return DELETE_SQL;
    }


    private int resolveLanguageId(Film entity) {
        if (entity.getLanguage() != null && entity.getLanguage().getLanguageId() > 0) {
            return entity.getLanguage().getLanguageId();
        }
        return 1;
    }

  
    @Override
    protected void bindInsertParams(PreparedStatement stmt, Film entity) throws SQLException {
        stmt.setString(1, entity.getTitle());
        stmt.setString(2, entity.getDescription());
        if (entity.getReleaseYear() != null) {
            stmt.setInt(3, entity.getReleaseYear());
        } else {
            stmt.setNull(3, Types.SMALLINT);
        }
        stmt.setInt(4, entity.getRentalDuration() > 0 ? entity.getRentalDuration() : 3);
        stmt.setBigDecimal(5, entity.getRentalRate() != null ? entity.getRentalRate() : BigDecimal.valueOf(4.99));
        stmt.setBigDecimal(6, entity.getReplacementCost() != null ? entity.getReplacementCost() : BigDecimal.valueOf(19.99));
        stmt.setString(7, entity.getRating() != null ? entity.getRating() : "PG");
        stmt.setInt(8, resolveLanguageId(entity));
        stmt.setBoolean(9, entity.isActive());
    }

  
    @Override
    protected void bindUpdateParams(PreparedStatement stmt, Film entity) throws SQLException {
        stmt.setString(1, entity.getTitle());
        stmt.setString(2, entity.getDescription());
        if (entity.getReleaseYear() != null) {
            stmt.setInt(3, entity.getReleaseYear());
        } else {
            stmt.setNull(3, Types.SMALLINT);
        }
        stmt.setInt(4, entity.getRentalDuration());
        stmt.setBigDecimal(5, entity.getRentalRate());
        stmt.setBigDecimal(6, entity.getReplacementCost());
        stmt.setString(7, entity.getRating());
        stmt.setInt(8, resolveLanguageId(entity));
        stmt.setBoolean(9, entity.isActive());
        stmt.setInt(10, entity.getFilmId());
    }

  
    @Override
    protected void setGeneratedId(Film entity, Object generatedKey) {
        if (generatedKey instanceof Number) {
            entity.setFilmId(((Number) generatedKey).intValue());
        }
    }
}