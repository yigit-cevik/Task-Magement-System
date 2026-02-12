package com.advprog.project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.advprog.project.Entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {
	

}
