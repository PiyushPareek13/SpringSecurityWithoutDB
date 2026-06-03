package com.spring.security.withoutdb.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.spring.security.withoutdb.model.Employee;

@Service
public class EmployeeService {

	private final Map<Long, Employee> employees = new ConcurrentHashMap<>();
	private final AtomicLong idSequence = new AtomicLong(1);

	public List<Employee> findAll() {
		return new ArrayList<>(employees.values());
	}

	public Optional<Employee> findById(Long id) {
		return Optional.ofNullable(employees.get(id));
	}

	public Employee create(Employee employee) {
		long id = idSequence.getAndIncrement();
		employee.setId(id);
		employees.put(id, employee);
		return employee;
	}

	public Optional<Employee> update(Long id, Employee employee) {
		if (!employees.containsKey(id)) {
			return Optional.empty();
		}
		employee.setId(id);
		employees.put(id, employee);
		return Optional.of(employee);
	}

	public boolean delete(Long id) {
		return employees.remove(id) != null;
	}

}
