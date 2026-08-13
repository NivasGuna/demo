package springpractice.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import springpractice.demo.entity.Employee;

public interface EmployeeRepository  extends JpaRepository<Employee,Long>{

}
