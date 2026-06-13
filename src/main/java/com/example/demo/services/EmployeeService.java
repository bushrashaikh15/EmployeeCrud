package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.example.demo.models.Employee;
import com.example.demo.repositories.EmployeeRepository;
import java.util.List;
import org.springframework.web.server.ResponseStatusException;
@Service
public class EmployeeService {
	 
	@Autowired
	private EmployeeRepository repository;
	
	public Employee saveEmployee(Employee employee) {
		Employee dbEmployee = repository.save(employee);
		return dbEmployee;
	}
	public List<Employee> getAllEmployees(){
		List<Employee> allEmployees = repository.findAll();
		return allEmployees;
	}
	
	//db query: delete from employee where id=___;
		public void deleteEmployeeById(int id) {
			getEmpById(id);
			repository.deleteById(id);
	}
	public Employee getEmpById(int id) {
//		Employee e = repository.findById(id).get();
//		return e;
		
		Employee e = repository.findById(id)
				.orElseThrow(()->
		new ResponseStatusException(HttpStatus.BAD_REQUEST,"Pls provide valid id"));
		return e;
	}
	public Employee updateEmployee(Employee employee) {
		getEmpById(employee.getId());
		Employee updatedEmployee= repository.save(employee);
		return updatedEmployee;
	}
}





