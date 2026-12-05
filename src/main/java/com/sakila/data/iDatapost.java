/**
 * Copyright (c) 2026 Melany Castillo Guzman. Todos los derechos reservados.
 * Proyecto Final INF514 - Programacion II Java (UASD).
 */
package com.sakila.data;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;


public interface iDatapost<T, ID> {

    T post(T entity) throws SQLException;
    List<T> get() throws SQLException;
    Optional<T> get(ID id) throws SQLException;
    List<T> get(Predicate<T> predicate) throws SQLException;
    boolean put(T entity) throws SQLException;
    boolean delete(ID id) throws SQLException;
}