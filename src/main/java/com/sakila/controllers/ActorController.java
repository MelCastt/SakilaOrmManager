/**
 * Copyright (c) 2026 Melany Castillo Guzman. Todos los derechos reservados.
 * Proyecto Final INF514 - Programacion II Java (UASD).
 */
package com.sakila.controllers;

import com.sakila.data.ActorData;
import com.sakila.models.Actor;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class ActorController {

    private final ActorData actorData;
    private final List<Actor> cacheActores;

   
    public ActorController() {
        this.actorData = new ActorData();
        this.cacheActores = new ArrayList<>();
    }

  
    public List<Actor> cargarTodos() throws SQLException {
        cacheActores.clear();
        cacheActores.addAll(actorData.get());
        return new ArrayList<>(cacheActores);
    }


    public List<Actor> obtenerListaEnMemoria() {
        return new ArrayList<>(cacheActores);
    }

  
    public Actor crearActor(String firstName, String lastName) throws SQLException {
        Actor actor = new Actor();
        actor.setFirstName(firstName != null ? firstName.trim().toUpperCase() : "");
        actor.setLastName(lastName != null ? lastName.trim().toUpperCase() : "");
        actor.setActive(true);

        Actor creado = actorData.post(actor);
        cacheActores.add(creado);
        return creado;
    }


    public Optional<Actor> buscarPorId(int id) throws SQLException {
        return actorData.get(id);
    }


    public List<Actor> buscarPorNombre(String criterio) {
        String filtro = criterio != null ? criterio.trim().toLowerCase() : "";
        return cacheActores.stream()
                .filter(a -> (a.getFirstName() != null && a.getFirstName().toLowerCase().contains(filtro))
                        || (a.getLastName() != null && a.getLastName().toLowerCase().contains(filtro)))
                .collect(Collectors.toList());
    }


    public boolean actualizarActor(Actor actor) throws SQLException {
        boolean actualizado = actorData.put(actor);
        if (actualizado) {
            cargarTodos();
        }
        return actualizado;
    }

 
    public boolean eliminarLogico(int id) throws SQLException {
        boolean eliminado = actorData.delete(id);
        if (eliminado) {
            cacheActores.removeIf(a -> a.getActorId() == id);
        }
        return eliminado;
    }
}