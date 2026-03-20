package com.bizflow.bizflow_backend.repository;

import com.bizflow.bizflow_backend.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    java.util.List<Task> findByAssignedTo(String assignedTo);
    java.util.List<Task> findByStatus(String status);
    java.util.List<Task> findByDepartment(String department);
}