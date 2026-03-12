package com.dao;

import javax.management.RuntimeErrorException;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.model.Employee;

import jakarta.transaction.Transactional;

@Component
@Transactional
public class EmployeeDao {

	@Autowired
	SessionFactory sessionFactory;

	public Employee getEmployee(int id) {
		Session session = getSession();
		Employee emp = session.find(Employee.class, id);
		return emp;

	}
	
	
	public void saveEmployee(Employee emp) {
		Session session = getSession();
		session.persist(emp);
		
		if(true) {
			throw new RuntimeException();
		}
		
		session.persist(new Employee("hdiedoei@gmail.com", 6267));
	}

	public Session getSession() {
		return sessionFactory.getCurrentSession();

	}

}
