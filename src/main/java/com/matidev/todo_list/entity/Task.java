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
}
