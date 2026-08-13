package springpractice.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import springpractice.demo.entity.Task;
import springpractice.demo.service.TaskService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/api/tasks")
@AllArgsConstructor
public class TaskController {

    private final  TaskService taskService;


    @GetMapping
    public ResponseEntity<List<Task>> getTasks() {
        return  ResponseEntity.ok(taskService.getTasks());
    }

    @GetMapping("{id}")
    public ResponseEntity<Task> getTask(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@Valid @RequestBody Task task) {
        return ResponseEntity.ok(taskService.createTask(task));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @Valid @RequestBody Task task) {
        return ResponseEntity.ok(taskService.updateTask(id, task));
    }


    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.ok("Task deleted successfully");

    }


    @GetMapping("/completed/{status}")
    public ResponseEntity<List<Task>> getTaskByCompletions(@PathVariable Boolean status) {
        return ResponseEntity.ok(taskService.getTasksByCompletionStatus(status));
    }
    
    
    @GetMapping("/search")
    public ResponseEntity<List<Task>> searchTaskByTitle(@RequestParam String title) {
        return ResponseEntity.ok(taskService.getTasksByTitle(title));
    }
    
    
    

}
