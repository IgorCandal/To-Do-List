package com.candal.To_Do_List.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.candal.To_Do_List.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long>{
}
