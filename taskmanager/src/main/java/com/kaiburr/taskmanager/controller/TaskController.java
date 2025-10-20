package com.kaiburr.taskmanager.controller;

import com.kaiburr.taskmanager.model.Task;
import com.kaiburr.taskmanager.repository.TaskRepository;
import com.kaiburr.taskmanager.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskRepository repo;
    private final TaskService service;

    // ✅ Get all tasks
    @GetMapping
    public ResponseEntity<?> getAllTasks() {
        List<Task> tasks = repo.findAll();
        if (tasks.isEmpty()) {
            return ResponseEntity.status(HttpStatus.OK).body("No tasks found in database.");
        }
        return ResponseEntity.ok(tasks);
    }

    // ✅ Get task by ID (returns 404 if not found)
    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable String id) {
        return repo.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("⚠️ Task with ID " + id + " not found."));
    }

    // ✅ Search tasks by name (case-insensitive)
    @GetMapping("/search")
    public ResponseEntity<?> searchTaskByName(@RequestParam String name) {
        List<Task> results = repo.findByNameContainingIgnoreCase(name);
        if (results.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("⚠️ No tasks found matching name: " + name);
        }
        return ResponseEntity.ok(results);
    }

    // ✅ Create a new task
    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Task task) {
        Task savedTask = repo.save(task);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("✅ Task created successfully with ID: " + savedTask.getId());
    }

    // ✅ Update or create task (PUT)
    @PutMapping
    public ResponseEntity<?> createOrUpdateTask(@RequestBody Task task) {
        Task updated = repo.save(task);
        return ResponseEntity.ok("✅ Task saved successfully with ID: " + updated.getId());
    }

    // ✅ Delete a task by ID (with message)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable String id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return ResponseEntity.ok("🗑️ Task with ID " + id + " deleted successfully!");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("⚠️ Task with ID " + id + " not found!");
        }
    }

    // ✅ Execute task (custom service logic)
    @PutMapping("/{id}/execute")
    public ResponseEntity<?> executeTask(@PathVariable String id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("⚠️ Task with ID " + id + " not found, cannot execute.");
        }
        Task executed = service.executeTask(id);
        return ResponseEntity.ok("🚀 Task with ID " + id + " executed successfully!");
    }
}
