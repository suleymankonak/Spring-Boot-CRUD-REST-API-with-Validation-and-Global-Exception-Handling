package com.SK.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SK.entity.Employee;

@Repository
public interface EmployeeRepostiory extends JpaRepository<Employee, Integer> {
//
//	@Query(value = "from Employee" , nativeQuery = false)
//	List<Employee> getAllEmployee(); 
//	
//	@Query(value = "select * from public.employee where user_id =:" , nativeQuery = true) //Parametre varsa ":" veya "?" ikisinden biri
//	Employee getEmployeeBySql(Integer user_id); 
//	
//	@Query(value = "from Employee s where s.user_id =: user_id" , nativeQuery = false) //Parametre varsa ":" veya "?" ikisinden biri
//	Employee getEmployeeByHql(Integer user_id); 
	
}
