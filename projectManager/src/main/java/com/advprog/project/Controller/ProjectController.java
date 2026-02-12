package com.advprog.project.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.advprog.project.Entity.Project;
import com.advprog.project.Entity.Task;
import com.advprog.project.Repository.ProjectRepository;
import com.advprog.project.Repository.TaskRepository;

@RestController
@RequestMapping("projects")
public class ProjectController {

	@Autowired
	ProjectRepository projRep;

	@Autowired
	TaskRepository taskRep;

	@GetMapping
	public List<Project> getAllProjetcs() {
		return projRep.findAll();
	}

	@PostMapping
	public Project createProject(@RequestBody Project p) {
		return projRep.save(p);
	}

	@PostMapping("/{projectId}/tasks")
	public Task addTask(@PathVariable Long projectId, @RequestBody Task task) {
		Project project = projRep.findById(projectId).orElse(null);
		if (project != null) {
			task.setProject(project);
			return taskRep.save(task);
		}
		return null;
	}

	@DeleteMapping("{id}")
	public String deleteProject(@PathVariable Long id) {
		projRep.deleteById(id);
		return "project" + id + "and its tasks were deleted";
	}

	@DeleteMapping("/tasks/{taskId}")
	public String deleteTask(@PathVariable Long taskId) {
		taskRep.deleteById(taskId);
		return "Task " + taskId + " was deleted.";
	}

}
