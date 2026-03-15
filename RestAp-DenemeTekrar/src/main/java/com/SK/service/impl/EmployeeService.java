package com.SK.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SK.dto.DtoEmployee;
import com.SK.dto.DtoEmployeeIU;
import com.SK.entity.Employee;
import com.SK.repository.EmployeeRepostiory;
import com.SK.service.IEmployeeService;

@Service
public class EmployeeService implements IEmployeeService {

	@Autowired 
	EmployeeRepostiory employeeRepostiory;

	@Override
	public DtoEmployee saveEmployee(DtoEmployeeIU dtoEmployeeIU) { //DTO GÜNCEL
		
		Employee employee = new Employee();
		DtoEmployee dtoEmployee = new DtoEmployee(); 
		
		BeanUtils.copyProperties(dtoEmployeeIU, employee);
		
		BeanUtils.copyProperties(employeeRepostiory.save(employee) , dtoEmployee);
		return dtoEmployee;
	}

	@Override
	public List<DtoEmployee> getAllEmployee() {
		List<DtoEmployee> dtolist = new ArrayList<>(); 
		List<Employee> allEmployee =  employeeRepostiory.findAll();
		for (Employee employee : allEmployee) {
			DtoEmployee employeeNew = new DtoEmployee(); 
			BeanUtils.copyProperties(employee, employeeNew);
			dtolist.add(employeeNew); 
		}
		return dtolist; 
		
	}

	@Override
	public DtoEmployee getEmployeeById(Integer id) {
	 Optional<Employee> employee= employeeRepostiory.findById(id); 
	 DtoEmployee dtoEmployee = new DtoEmployee(); 
	 
	 if(employee.isPresent()) {

		 BeanUtils.copyProperties(employee.get(),dtoEmployee); 
		 return dtoEmployee; 
		 
	 }
		return null;
	}

	@Override
	public List<DtoEmployee> deleteEmployeeById(Integer id) {
	 
		//employeeRepostiory.delete(getEmployeeById(id));
		List<DtoEmployee> dtoEmployees = new ArrayList<>(); 
		
		
		Optional<Employee> employee  =  employeeRepostiory.findById(id); 
		if(employee.isPresent()) {
			employeeRepostiory.delete(employee.get());
		for (DtoEmployee dtoEmployee : getAllEmployee()) {
		     dtoEmployees.add(dtoEmployee); 
		}	
		return dtoEmployees; 
		}
		
		return null; 
	}

	@Override
	public DtoEmployee updateEmployeeById(Integer id, DtoEmployeeIU updatEmployee) {
//		
		DtoEmployee dtoEmployee = new DtoEmployee(); 
//		DtoEmployee DBemployee	= getEmployeeById(id);
//		Employee employee = new Employee(); 
//		if(DBemployee != null) {
//			DBemployee.setUserName(updatEmployee.getUserName()); 
//			DBemployee.setUserLastName(updatEmployee.getUserLastName());
//			BeanUtils.copyProperties(DBemployee, employee);
//			employeeRepostiory.save(employee); 
//			return DBemployee; 
//		}
		
		Optional<Employee> findEmployee =  employeeRepostiory.findById(id); 
		if(findEmployee.isPresent()) {
			Employee findNewEmployee = findEmployee.get();
			findNewEmployee.setUserName(updatEmployee.getUserName());
			findNewEmployee.setUserLastName(updatEmployee.getUserLastName());
			findNewEmployee.setUserAge(updatEmployee.getUserAge());
			
//			dtoEmployee.setUserName(findNewEmployee.getUserName()); UZUN YOL ÖNERİLMEZ

//			dtoEmployee.setUserLastName(findNewEmployee.getLastUserName()); UZUN YOL ÖNERİLMEZ
			
			employeeRepostiory.save(findNewEmployee); 
			
			BeanUtils.copyProperties(findNewEmployee, dtoEmployee); //Kısayol Önerilir
			
		}
			return dtoEmployee;
			
			
			
		
	}

	
	
	
}
