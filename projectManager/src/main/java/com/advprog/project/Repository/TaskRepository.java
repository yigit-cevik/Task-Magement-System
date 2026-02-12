package com.advprog.project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.advprog.project.Entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
