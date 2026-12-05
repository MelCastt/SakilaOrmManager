/**
 * Copyright (c) 2026 Melany Castillo Guzman. Todos los derechos reservados.
 * Proyecto Final INF514 - Programacion II Java (UASD).
 */
package com.sakila.data;

import com.sakila.models.Actor;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

public final class ActorData extends DataContext<Actor, Integer> {

    private static final String SELECT_ALL =
            "SELECT actor_id, first_name, last_name, active, last_update FROM actor WHERE active = 1 ORDER BY actor_id";
    private static final String SELECT_BY_ID =
            "SELECT actor_id, first_name, last_name, active, last_update FROM actor WHERE actor_id = ?";
    private static final String INSERT_SQL =
            "INSERT INTO actor (first_name, last_name, active) VALUES (?, ?, ?)";
    private static final String UPDATE_SQL =
            "UPDATE actor SET first_name = ?, last_name = ?, active = ? WHERE actor_id = ?";
    private static final String DELETE_SQL =
            "UPDATE actor SET active = 0 WHERE actor_id = ?";


    @Override
    protected Actor mapRow(ResultSet rs) throws SQLException {
        Actor actor = new Actor();
        actor.setActorId(rs.getInt("actor_id"));
        actor.setFirstName(rs.getString("first_name"));
        actor.setLastName(rs.getString("last_name"));
        actor.setActive(rs.getBoolean("active"));
        Timestamp ts = rs.getTimestamp("last_update");
        if (ts != null) {
            actor.setLastUpdate(ts.toLocalDateTime());
        }
        return actor;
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

  
    @Override
    protected void bindInsertParams(PreparedStatement stmt, Actor entity) throws SQLException {
        stmt.setString(1, entity.getFirstName());
        stmt.setString(2, entity.getLastName());
        stmt.setBoolean(3, entity.isActive());
    }

  
    @Override
    protected void bindUpdateParams(PreparedStatement stmt, Actor entity) throws SQLException {
        stmt.setString(1, entity.getFirstName());
        stmt.setString(2, entity.getLastName());
        stmt.setBoolean(3, entity.isActive());
        stmt.setInt(4, entity.getActorId());
    }

 
    @Override
    protected void setGeneratedId(Actor entity, Object generatedKey) {
        if (generatedKey instanceof Number) {
            entity.setActorId(((Number) generatedKey).intValue());
        }
    }
}