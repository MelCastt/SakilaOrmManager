/**
 * Copyright (c) 2026 Melany Castillo Guzman. Todos los derechos reservados.
 * Proyecto Final INF514 - Programacion II Java (UASD).
 */
package com.sakila.models;

public class Actor extends Entity {

    private int actorId;
    private String firstName;
    private String lastName;

    public Actor() {
    }

    public Actor(int actorId, String firstName, String lastName) {
        this.actorId = actorId;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public int getActorId() {
        return actorId;
    }

    public void setActorId(int actorId) {
        this.actorId = actorId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Override
    public String toString() {
        return "Actor{id=" + actorId + ", name='" + firstName + " " + lastName
                + "', active=" + isActive() + "}";
    }
}