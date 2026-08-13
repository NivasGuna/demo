package springpractice.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import springpractice.demo.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {


    List<Task> findByCompleted(Boolean completed);

    List<Task> findByTitleContaining(String title);


    @Query("select t from Task t where t.completed = :completed")
    List<Task> findTasksByCompletionStatus(@Param("completed") Boolean completed);

}
