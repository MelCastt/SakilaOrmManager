/**
 * Copyright (c) 2026 Melany Castillo Guzman. Todos los derechos reservados.
 * Proyecto Final INF514 - Programacion II Java (UASD).
 */
package com.sakila.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;


public abstract class DataContext<T, ID> implements iDatapost<T, ID> {


    protected final Connection getConnection() throws SQLException {
        return DatabaseConnection.getConnection();
    }

    protected abstract T mapRow(ResultSet rs) throws SQLException;

    protected abstract String getSelectAllSql();
 
    protected abstract String getSelectByIdSql();

    protected abstract String getInsertSql();

    protected abstract String getUpdateSql();
 
    protected abstract String getDeleteSql();
  
    protected abstract void bindInsertParams(PreparedStatement stmt, T entity) throws SQLException;

    protected abstract void bindUpdateParams(PreparedStatement stmt, T entity) throws SQLException;
 
    protected abstract void setGeneratedId(T entity, Object generatedKey);

 
    protected final List<T> queryList(String sql) throws SQLException {
        List<T> results = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                results.add(mapRow(rs));
            }
        }
        return results;
    }

  
    protected final Optional<T> queryById(String sql, ID id) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setObject(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }
        return Optional.empty();
    }

 
    @Override
    public final T post(T entity) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(getInsertSql(), Statement.RETURN_GENERATED_KEYS)) {
            bindInsertParams(stmt, entity);
            int affectedRows = stmt.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet keys = stmt.getGeneratedKeys()) {
                    if (keys.next()) {
                        setGeneratedId(entity, keys.getObject(1));
                    }
                }
            }
        }
        return entity;
    }


    @Override
    public final List<T> get() throws SQLException {
        return queryList(getSelectAllSql());
    }

 
    @Override
    public final Optional<T> get(ID id) throws SQLException {
        return queryById(getSelectByIdSql(), id);
    }


    @Override
    public final List<T> get(Predicate<T> predicate) throws SQLException {
        return get().stream().filter(predicate).collect(Collectors.toList());
    }

  
    @Override
    public final boolean put(T entity) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(getUpdateSql())) {
            bindUpdateParams(stmt, entity);
            return stmt.executeUpdate() > 0;
        }
    }


    @Override
    public final boolean delete(ID id) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(getDeleteSql())) {
            stmt.setObject(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}