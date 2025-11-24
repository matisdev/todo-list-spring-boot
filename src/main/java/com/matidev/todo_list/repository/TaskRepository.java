package com.matidev.todo_list.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.matidev.todo_list.entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
	// ¡Aquí no hay código! 
    // Al extender de JpaRepository, heredamos toda la magia para hacer CRUD.
    // <Task, Long> significa: Manejo la entidad "Task" y su ID es de tipo "Long".
}
