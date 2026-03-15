package com.SK.controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SK.controller.IEmployeeController;
import com.SK.dto.DtoEmployee;
import com.SK.dto.DtoEmployeeIU;
import com.SK.entity.Employee;
import com.SK.service.impl.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/api/employee")
public class RestEmployeeController implements IEmployeeController {
	@Autowired
	EmployeeService employeeService;

	@PostMapping("/save-employee")
	@Override
	public DtoEmployee saveEmployee(@RequestBody @Valid DtoEmployeeIU employee) {

		return employeeService.saveEmployee(employee);
	}

	@GetMapping("/get-employee")
	@Override
	public List<DtoEmployee> getAllEmployee() {
		return employeeService.getAllEmployee();
	}

	@GetMapping("/get-employee/{id}") //path = "/get-employee/{id}" kullanmak daha güvenli
	@Override
	public DtoEmployee getEmployeeById(@PathVariable(name = "id") Integer id) {
	
		return employeeService.getEmployeeById(id);
	}

	@DeleteMapping(path = "delete-employee/{id}")
	@Override
	public List<DtoEmployee> deleteEmployeeById(@PathVariable(name = "id") Integer id) {
		return employeeService.deleteEmployeeById(id);
	}

	@PutMapping(path = "update-employee/{id}")
	@Override
	public DtoEmployee updateEmployeeById(@PathVariable(name = "id") Integer id, @RequestBody DtoEmployeeIU updatEmployee) {
		
		return employeeService.updateEmployeeById(id, updatEmployee);
	}

}
