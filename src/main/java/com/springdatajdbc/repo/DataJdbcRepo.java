package com.springdatajdbc.repo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.springdatajdbc.service.Employee;

@Repository
public class DataJdbcRepo {

	@Autowired
	private JdbcTemplate jdbctemplate;
	
	String sql="INSERT INTO Employee(id,name,floor) VALUES (?,?,?)";
	
	public void input(Employee emp) {
		
		jdbctemplate.update(sql,emp.getId(),emp.getName(),emp.getFloor());
		
	}

	
	
	
}
