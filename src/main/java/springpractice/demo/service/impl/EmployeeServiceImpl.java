package springpractice.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import springpractice.demo.dto.EmployeeDto;
import springpractice.demo.entity.Employee;
import springpractice.demo.exception.ResourceNotFound;
import springpractice.demo.mapper.EmployeeMapper;
import springpractice.demo.repository.EmployeeRepository;
import springpractice.demo.service.EmployeeService;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {

        Employee employee = employeeRepository.save(EmployeeMapper.mapToEmployee(employeeDto));

        return EmployeeMapper.mapToEmployeeDto(employee);

    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFound("employee not exists with give id  " + employeeId));

        return EmployeeMapper.mapToEmployeeDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
        List<EmployeeDto> employees = employeeRepository.findAll().stream().map((e)->EmployeeMapper.mapToEmployeeDto(e)).toList();
        return employees;
    }

    @Override
    public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee) {
       Employee employee = employeeRepository.findById(employeeId).orElseThrow(() -> new ResourceNotFound("employee not exists with give id  " + employeeId));
       employee.setFirstName(updatedEmployee.getFirstName());
       employee.setLastName(updatedEmployee.getLastName());
       employee.setEmail(updatedEmployee.getEmail());
       employeeRepository.save(employee);
       return EmployeeMapper.mapToEmployeeDto(employee);
    }

    @Override
    public void deleteEmployee(Long employeeId) {

        employeeRepository.findById(employeeId).orElseThrow(() -> new ResourceNotFound("employee not exists with give id  " + employeeId));
        employeeRepository.deleteById(employeeId);
   }

}
