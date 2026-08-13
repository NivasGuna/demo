package springpractice.demo.service;

import java.util.List;

import springpractice.demo.entity.Task;

public interface TaskService {

    List<Task> getTasks();

    Task getTaskById(Long id);

    Task createTask(Task task);

    Task updateTask(Long id, Task task);

    void deleteTask(Long id);

    List<Task> getTasksByCompletionStatus(Boolean status);

    List<Task> getTasksByTitle(String title);

}
