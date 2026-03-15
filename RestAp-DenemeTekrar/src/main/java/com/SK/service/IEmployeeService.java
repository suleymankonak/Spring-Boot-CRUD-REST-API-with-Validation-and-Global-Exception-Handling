package com.SK.service;

import java.util.List;

import com.SK.dto.DtoEmployee;
import com.SK.dto.DtoEmployeeIU;

public interface IEmployeeService {
	
	public DtoEmployee saveEmployee(DtoEmployeeIU employee); //DTO GÜNCELLENDİ 
	public List<DtoEmployee> getAllEmployee(); 
	public DtoEmployee getEmployeeById(Integer id); 
	public List<DtoEmployee> deleteEmployeeById(Integer id); 
	public DtoEmployee updateEmployeeById(Integer id , DtoEmployeeIU updatEmployee); 
	
}
