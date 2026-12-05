/**
 * Copyright (c) 2026 Melany Castillo Guzman. Todos los derechos reservados.
 * Proyecto Final INF514 - Programacion II Java (UASD).
 */
package com.sakila.models;

import java.time.LocalDateTime;


public abstract class Entity {

    private boolean active = true;
    private LocalDateTime lastUpdate;

    public boolean isActive() {
        return active;
    }

  
    public void setActive(boolean active) {
        this.active = active;
    }

 
    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

 
    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
}