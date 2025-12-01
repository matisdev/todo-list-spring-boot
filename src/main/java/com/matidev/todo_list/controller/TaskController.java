package com.matidev.todo_list.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.matidev.todo_list.entity.Task;
import com.matidev.todo_list.service.TaskService;

@RestController // 1. Le dice a Spring que devuelva JSON y gestione las peticiones HTTP
@RequestMapping("/api/v1/tasks") // 2. URL base para todos los métodos
public class TaskController {
	
	private final TaskService taskService; // Inyectamos el servicio
	
	// Inyección de Dependencias por Constructor (La forma robusta que aprendimos)
	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}
	
	// Método 1: GET (Obtener todas las tareas)
	@GetMapping // Mapea la peticion GET a la URL base ("/api/v1/tasks")
	public List<Task> getAllTasks(){
		return taskService.getAllTask();
	}
}
