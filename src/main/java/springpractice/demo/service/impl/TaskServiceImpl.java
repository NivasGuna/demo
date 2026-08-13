package springpractice.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import springpractice.demo.entity.Task;
import springpractice.demo.exception.ResourceNotFound;
import springpractice.demo.repository.TaskRepository;
import springpractice.demo.service.TaskService;

@Service
@AllArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Override
    public List<Task> getTasks() {

        return taskRepository.findAll();
    }

    @Override
    public Task getTaskById(Long id) {

        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("unable to find the given user details"));
    }

    @Override
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public Task updateTask(Long id, Task task) {
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("unable to find the given user details"));
        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        return taskRepository.save(existingTask);
    }

    @Override
    public void deleteTask(Long id) {
        taskRepository.findById(id).orElseThrow(() -> new ResourceNotFound("Task not found"));
        taskRepository.deleteById(id);
    }

    @Override
    public List<Task> getTasksByCompletionStatus(Boolean status) {
        return taskRepository.findTasksByCompletionStatus(status);
    }

    @Override
    public List<Task> getTasksByTitle(String title) {

        return taskRepository.findByTitleContaining(title);
    }

}
