# Sakila ORM Data Manager

```mermaid
classDiagram
class DatabaseConnection {
-String URL
-String USER
-String PASSWORD
+getConnection() Connection
}

class DataContext {
        -List~Actor~ actors
        -List~Film~ films
        +cargarDatosIniciales() void
        +getActors() List~Actor~
        +getFilms() List~Film~
    }

    class ActorData {
        +listarActivos() List~Actor~
        +insertar(Actor) boolean
        +actualizar(Actor) boolean
        +darDeBajaLogica(int) boolean
    }

    class FilmData {
        +listarActivos() List~Film~
        +insertar(Film) boolean
        +darDeBajaLogica(int) boolean
    }

    class Main {
        +main(String[] args) void
    }

    Main --> DataContext
    DataContext --> ActorData
    DataContext --> FilmData
    ActorData --> DatabaseConnection
    FilmData --> DatabaseConnection```
    
    
