package com.example.employee.Service;

import com.example.employee.DTO.APIResponseDto;
import com.example.employee.DTO.BookDto;
import com.example.employee.DTO.EmployeeDto;
import com.example.employee.Exception.EmployeeNotFoundException;
import com.example.employee.Exception.ResourceNotFoundException;
import com.example.employee.Model.Employee;
import com.example.employee.Repository.EmployeeRepo;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final BookClient bookClient;

    private final EmployeeRepo employeeRepo;

    public EmployeeServiceImpl(EmployeeRepo employeeRepo, BookClient bookClient) {
        this.employeeRepo = employeeRepo;
        this.bookClient = bookClient;
    }

    @Override
    public Employee createEmployee(Employee employee) {

        return employeeRepo.save(employee);
    }

    @Override
    //@CircuitBreaker(name = "employee", fallbackMethod = "getEmployeeByIdFallback")
    @Retry(name = "employee", fallbackMethod = "getEmployeeByIdFallback")
    public APIResponseDto getEmployeeById(Long id) {

        Employee emp = employeeRepo.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));

        return buildApiResponse(emp, true);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepo.findAll();
    }

    @Override
    public APIResponseDto updateEmployee(Long id, Employee employee) {
        Employee existing = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        existing.setName(employee.getName());
        existing.setEmail(employee.getEmail());
        existing.setBookId(employee.getBookId());

        Employee updatedEmployee = employeeRepo.save(existing);
        return buildApiResponse(updatedEmployee, false);
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee existing = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        employeeRepo.delete(existing);
    }

    private APIResponseDto buildApiResponse(Employee employee, boolean requireBook) {
        if (requireBook && employee.getBookId() == null) {
            throw new ResourceNotFoundException(
                    "Employee with id " + employee.getId() + " has no bookId mapped (bookId=" + employee.getBookId()
                            + ")");
        }

        BookDto bookDto = null;
        if (employee.getBookId() != null) {
            bookDto = bookClient.getBookById(employee.getBookId());
        }

        EmployeeDto employeeDto = new EmployeeDto(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getBookId());

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setBookDto(bookDto);
        apiResponseDto.setEmployeeDto(employeeDto);

        return apiResponseDto;
    }

    public APIResponseDto getEmployeeByIdFallback(Long id,Exception exception) {

        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));

        BookDto bookDto = new BookDto();
        bookDto.setId(1L);
        bookDto.setAuthor("Enid Blyton");
        bookDto.setIsbn("ISBN-007");
        bookDto.setTitle("Famous Five");
        bookDto.setQuantity(100);
        
        EmployeeDto employeeDto = new EmployeeDto(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getBookId());

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setBookDto(bookDto);
        apiResponseDto.setEmployeeDto(employeeDto);

        return apiResponseDto;

    }

}