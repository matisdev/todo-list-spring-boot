package com.matidev.todo_list.entity;

import jakarta.persistence.*;
import lombok.Data;


@Entity // Representamos una tabla en la base de datos
@Data 	// Lombok genera setters, getters y toString automaticamente.
@Table(name = "tasks") // Definimos el nombre exacto de la tabla.

public class Task {
	@Id // Primera key
	@GeneratedValue(strategy = GenerationType.IDENTITY) // El ID se autogenera (1, 2, 3 ...)
	
	private Long Id;
	
	private String title;
	private String description;
	private boolean completed = false; // Por defecto, la tarea no esta terminada
}
/*

package com.tu_nombre.todo_list.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private boolean completed = false;

    // 1. CONSTRUCTOR VACÍO (Obligatorio para JPA/Hibernate)
    public Task() {
    }

    // 2. CONSTRUCTOR CON ARGUMENTOS (Para facilitar crear objetos)
    public Task(String title, String description, boolean completed) {
        this.title = title;
        this.description = description;
        this.completed = completed;
    }

    // 3. GETTERS Y SETTERS (Para acceder y modificar los campos privados)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() { // Para booleanos se usa "is" en vez de "get"
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    // 4. toString (Para que al imprimir el objeto no salga "Task@45a8b9")
    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", completed=" + completed +
                '}';
    }
    
    // También se suelen implementar equals() y hashCode(), que Lombok también hace.
}
 
*/