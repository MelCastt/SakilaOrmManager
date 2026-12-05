/**
 * Copyright (c) 2026 Melany Castillo Guzman. Todos los derechos reservados.
 * Proyecto Final INF514 - Programacion II Java (UASD).
 */
package com.sakila.models;

public class Language extends Entity {

    private int languageId;
    private String name;

    public Language() {
    }

    public Language(int languageId, String name) {
        this.languageId = languageId;
        this.name = name;
    }

    public int getLanguageId() {
        return languageId;
    }

    public void setLanguageId(int languageId) {
        this.languageId = languageId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Language{id=" + languageId + ", name='" + name + "', active=" + isActive() + "}";
    }
}