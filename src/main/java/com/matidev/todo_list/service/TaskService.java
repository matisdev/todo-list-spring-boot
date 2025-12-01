package com.matidev.todo_list.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.matidev.todo_list.entity.Task;
import com.matidev.todo_list.repository.TaskRepository;

@Service // 1. Le dice a Spring: "Aquí está la lógica de negocio"
public class TaskService {

	private final TaskRepository taskRepository; /// 2. Inmutabilidad
	
	// 3 Inyeccion de Dependecias por CONSTRUCTOR;
	// Esta es la forma "Profesional" de conectar componentes (mejor que @Autowired en la variable)
	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}
	
	// --- Métodos Lógicos ---
	
	// Obtener todas las tareas
	public List<Task> getAllTask(){
		return taskRepository.findAll();
	}
	
	// Guardar una nueva tarea	
	public Task createTask(Task task) {
		// Aquí podrías poner reglas extra. Ej: "Si el título está vacío, lanza error".
        // Por ahora, solo guardamos.
		return taskRepository.save(task);
	}
	
	// Borrar tarea
	public void deleteTask(Long id) {
		taskRepository.deleteById(id);
	}
	
}
