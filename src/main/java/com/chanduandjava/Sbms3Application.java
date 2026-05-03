package com.chanduandjava;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import com.chanduandjava.entity.Employee;
import com.chanduandjava.respository.EmployeeRepository;

@SpringBootApplication
public class Sbms3Application implements CommandLineRunner {

	@Autowired
	EmployeeRepository employeeRepository;
	
	public static void main(String[] args) {
		SpringApplication.run(Sbms3Application.class, args);
	}
	
	@Override
	public void run(String... args) throws Exception {
		
		System.err.println("run method");
		
		
		
//		 Employee e1 = new Employee("Ram", "Male", 50000.0, "IT", "Pune", "Bhosari");
//	        Employee e2 = new Employee("Shyam", "Male", 45000.0, "HR", "Mumbai", "Andheri");
//	        Employee e3 = new Employee("Sita", "Female", 55000.0, "Finance", "Pune", "Hinjewadi");
//	        Employee e4 = new Employee("Gita", "Female", 60000.0, "IT", "Nashik", "CBS");
//	        Employee e5 = new Employee("Amit", "Male", 48000.0, "Sales", "Delhi", "Karol Bagh");
//	        Employee e6 = new Employee("Ravi", "Male", 52000.0, "IT", "Pune", "Wakad");
//	        Employee e7 = new Employee("Neha", "Female", 47000.0, "HR", "Nagpur", "Sitabuldi");
//	        Employee e8 = new Employee("Priya", "Female", 53000.0, "Finance", "Mumbai", "Dadar");
//	        Employee e9 = new Employee("Kiran", "Male", 51000.0, "IT", "Pune", "Baner");
//	        Employee e10 = new Employee("Anil", "Male", 49000.0, "Sales", "Delhi", "Dwarka");
//
//	        Employee e11 = new Employee("Sunil", "Male", 47000.0, "HR", "Pune", "Akurdi");
//	        Employee e12 = new Employee("Rohit", "Male", 55000.0, "IT", "Mumbai", "Borivali");
//	        Employee e13 = new Employee("Pooja", "Female", 60000.0, "Finance", "Pune", "Katraj");
//	        Employee e14 = new Employee("Sneha", "Female", 58000.0, "HR", "Nashik", "Panchavati");
//	        Employee e15 = new Employee("Vikas", "Male", 62000.0, "IT", "Pune", "Magarpatta");
//	        Employee e16 = new Employee("Deepak", "Male", 50000.0, "Sales", "Delhi", "Rohini");
//	        Employee e17 = new Employee("Kavita", "Female", 54000.0, "Finance", "Mumbai", "Thane");
//	        Employee e18 = new Employee("Raj", "Male", 56000.0, "IT", "Pune", "Hadapsar");
//	        Employee e19 = new Employee("Meena", "Female", 48000.0, "HR", "Nagpur", "Dharampeth");
//	        Employee e20 = new Employee("Suresh", "Male", 51000.0, "Sales", "Pune", "Nigdi");
//
//	        Employee e21 = new Employee("Ajay", "Male", 53000.0, "IT", "Pune", "Chinchwad");
//	        Employee e22 = new Employee("Vijay", "Male", 55000.0, "Finance", "Mumbai", "Chembur");
//	        Employee e23 = new Employee("Rani", "Female", 60000.0, "HR", "Pune", "Swargate");
//	        Employee e24 = new Employee("Komal", "Female", 58000.0, "IT", "Nashik", "Gangapur");
//	        Employee e25 = new Employee("Rahul", "Male", 62000.0, "Sales", "Delhi", "Lajpat Nagar");
//
//	        Employee e26 = new Employee("Arjun", "Male", 50000.0, "IT", "Pune", "Kharadi");
//	        Employee e27 = new Employee("Varsha", "Female", 52000.0, "Finance", "Mumbai", "Malad");
//	        Employee e28 = new Employee("Manoj", "Male", 48000.0, "HR", "Nagpur", "Wardha Road");
//	        Employee e29 = new Employee("Alok", "Male", 51000.0, "IT", "Pune", "Pimpri");
//	        Employee e30 = new Employee("Seema", "Female", 53000.0, "Sales", "Delhi", "Janakpuri");
//
//	        Employee e31 = new Employee("Nitin", "Male", 54000.0, "IT", "Pune", "Warje");
//	        Employee e32 = new Employee("Anita", "Female", 56000.0, "Finance", "Mumbai", "Goregaon");
//	        Employee e33 = new Employee("Mahesh", "Male", 58000.0, "HR", "Nashik", "Indira Nagar");
//	        Employee e34 = new Employee("Rakesh", "Male", 60000.0, "IT", "Pune", "Shivajinagar");
//	        Employee e35 = new Employee("Lata", "Female", 62000.0, "Sales", "Delhi", "Saket");
//
//	        Employee e36 = new Employee("Ganesh", "Male", 50000.0, "IT", "Pune", "Aundh");
//	        Employee e37 = new Employee("Bhavna", "Female", 52000.0, "Finance", "Mumbai", "Powai");
//	        Employee e38 = new Employee("Harish", "Male", 48000.0, "HR", "Nagpur", "Trimurti Nagar");
//	        Employee e39 = new Employee("Yogesh", "Male", 51000.0, "IT", "Pune", "Kothrud");
//	        Employee e40 = new Employee("Rekha", "Female", 53000.0, "Sales", "Delhi", "Pitampura");
//
//	        Employee e41 = new Employee("Tarun", "Male", 54000.0, "IT", "Pune", "Viman Nagar");
//	        Employee e42 = new Employee("Divya", "Female", 56000.0, "Finance", "Mumbai", "Bandra");
//	        Employee e43 = new Employee("Sameer", "Male", 58000.0, "HR", "Nashik", "College Road");
//	        Employee e44 = new Employee("Kunal", "Male", 60000.0, "IT", "Pune", "FC Road");
//	        Employee e45 = new Employee("Asha", "Female", 62000.0, "Sales", "Delhi", "Connaught Place");
//
//	        Employee e46 = new Employee("Prakash", "Male", 50000.0, "IT", "Pune", "Yerwada");
//	        Employee e47 = new Employee("Swati", "Female", 52000.0, "Finance", "Mumbai", "Kurla");
//	        Employee e48 = new Employee("Dinesh", "Male", 48000.0, "HR", "Nagpur", "Sadar");
//	        Employee e49 = new Employee("Akash", "Male", 51000.0, "IT", "Pune", "Talawade");
//	        Employee e50 = new Employee("Pallavi", "Female", 53000.0, "Sales", "Delhi", "Noida");
//
//	        // Add all employees into list
//	        List<Employee> employees = Arrays.asList(
//	                e1,e2,e3,e4,e5,e6,e7,e8,e9,e10,
//	                e11,e12,e13,e14,e15,e16,e17,e18,e19,e20,
//	                e21,e22,e23,e24,e25,e26,e27,e28,e29,e30,
//	                e31,e32,e33,e34,e35,e36,e37,e38,e39,e40,
//	                e41,e42,e43,e44,e45,e46,e47,e48,e49,e50
//	        );
//
//	        // Save all
//	        employeeRepository.saveAll(employees);
//
//	        System.out.println("All 50 employees saved!");
		
		
		
////		pagination
//		int pageNO=1;
//		PageRequest of=PageRequest.of(pageNO-1, 10);
////		ALT+shift+L
//		Page<Employee>page= employeeRepository.findAll(of);
//		
//		List<Employee>employees= page.getContent();
//		
//		for(Employee emp:employees)
//		{
//			System.err.println(emp);
//		}
		
////		default ascending 
//		Sort by = Sort.by("city");
//		
//		List<Employee> all = employeeRepository.findAll(by);
//		
//		all.forEach(p->System.err.println(p));
//		
		
//		filtering
		
//		Employee emp=new Employee();
//		emp.setGender("male");
//		emp.setDep("IT");
////		emp.setCity("pune");
//		emp.setSalary(50000.0);
//		
//		Example<Employee> of = Example.of(emp);
//		
//		List<Employee> all = employeeRepository.findAll(of);
//		all.forEach(i->System.err.println(i));
		
		

		
		
//		Custom Methods provided by JPA
		
//		should start with only  findby=> byMame
		
//		employeeRepository.findByDepAndGender("IT","male").forEach(i->System.err.println(i));
		
//		employeeRepository.findBySalary(50000.0).forEach(i->System.err.println(i));
		
//		employeeRepository.findBySalaryLessThan(50000.0).forEach(i->System.err.println(i));
		
//		employeeRepository.findByNameStartingWith("p").forEach(i->System.err.println(i));
		 
		
		
		
		
		
		
		
	}
	
	 

}
