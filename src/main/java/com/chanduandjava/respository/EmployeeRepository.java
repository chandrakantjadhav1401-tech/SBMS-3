package com.chanduandjava.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chanduandjava.entity.Employee;
import java.util.List;


@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{

//	List<Employee> findByDep(String dep);
	
//	List<Employee> findByDepAndGender(String dep, String gender);
	
//	List<Employee> findBySalary(Double salary);
	
//	  List<Employee> findBySalaryLessThan(Double salary);
	
//List<Employee>	findByNameStartingWith(String firstChar);

}
