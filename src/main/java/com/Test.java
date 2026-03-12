package com;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.dao.EmployeeDao;
import com.model.Employee;

public class Test {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		EmployeeDao employee  = context.getBean("employeeDao", EmployeeDao.class);
		
		Employee emp = employee.getEmployee(1);
		System.out.println(emp);
		
		employee.saveEmployee(new Employee("excedei@gmail.com",2340 )); //this data also wont be there in db as there is exception everything is rolled back
		

	}

}
