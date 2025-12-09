package com.matidev.todo_list.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
	
	// Método 2:  POST (Crear tarea nueva)
	@PostMapping
	public Task createTask(@RequestBody Task task) {
		// @RequestBody es MÁGICO:
        // Toma el JSON que envías (ej: { "title": "Estudiar" }) 
        // y lo convierte automáticamente en un objeto Java 'Task'.
		
		return taskService.createTask(task);
	}
	
	// Método 3: DELETE (Eliminar una tarea)
	@DeleteMapping("/{id}")
	public void deleteTask(@PathVariable Long id) {
		taskService.deleteTask(id);
	}
	
	// Método 4: PUT (Actualizar tarea)
	@PutMapping("/{id}")
	public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
		// Recibimos el ID por la URL y los datos nuevos en el JSON (Body)
		
		return taskService.updateTask(id, task);
	}
}
