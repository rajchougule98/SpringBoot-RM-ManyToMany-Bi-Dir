package com.cjc.app;

import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.cjc.app.model.Employee;
import com.cjc.app.model.Laptop;
import com.cjc.app.repository.EmployeeRepository;
import com.cjc.app.repository.LaptopRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {

		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);

		EmployeeRepository employeeRepository = context.getBean(EmployeeRepository.class);

		Optional<Employee> optional = employeeRepository.findById(1001);

		Employee emp = optional.get();

		System.out.println("\t***Employee Information***\n");

		System.out.println("Employee Id :" + emp.getEid());
		System.out.println("Employee Name :" + emp.getEname());
		System.out.println("Employee Designation :" + emp.getDesignation());
		System.out.println("Employee Salary :" + emp.getSalary());
		System.out.println("Laptop Id :" + emp.getLap().getLid());
		System.out.println("Laptop Name :" + emp.getLap().getLapName());
		System.out.println("Laptop Color :" + emp.getLap().getColor());
		System.out.println("Laptop Price :" + emp.getLap().getPrice());
		
		System.out.println("\t*************\n");

	}

	private static void insertRecord(EmployeeRepository employeeRepository) {
		Laptop lap = new Laptop();
		lap.setLid(1);
		lap.setLapName("Asus");
		lap.setColor("Navy");
		lap.setPrice(52000);

		Employee emp = new Employee();
		emp.setEid(1001);
		emp.setEname("John");
		emp.setDesignation("Tester");
		emp.setSalary(40000);

		// assign laptop to Employee
		emp.setLap(lap);

		// save Object in Database
		employeeRepository.save(emp);
	}

}
