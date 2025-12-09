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
	
	// Actulizar los datos
	public Task updateTask(Long id, Task info) {
		// 1. Buscar la tarea por ID
        // findById devuelve un "Optional" (una cajita que puede tener datos o estar vacía).
		Task existingTask = taskRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Tarea no encontrada"));// Si la caja está vacía, explota.
		
		// 2. Actualizar los campos con la nueva información
		existingTask.setTitle(info.getTitle());
		existingTask.setDescription(info.getDescription());
		existingTask.setCompleted(info.isCompleted());
		
		// 3. Guardar los cambios
        // .save() es inteligente: si el objeto ya tiene ID, ACTUALIZA. Si no tiene, CREA.
		return taskRepository.save(existingTask);
	}
	
}
