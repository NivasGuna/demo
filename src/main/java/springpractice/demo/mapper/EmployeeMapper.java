package springpractice.demo.mapper;

import springpractice.demo.dto.EmployeeDto;
import springpractice.demo.entity.Employee;

public class EmployeeMapper {

    // Convert Entity to DTO
    public static EmployeeDto mapToEmployeeDto(Employee employee) {

        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );
    }

    // Convert DTO to Entity
    public static Employee mapToEmployee(EmployeeDto employeeDto) {

        return new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
    }
}
