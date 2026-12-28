package com.service;

import com.dao.EmployeeDao;
import com.entity.Employee;

public class EmployeeService {

	public String insertData(Employee e) {
		EmployeeDao dao = new EmployeeDao();
		return dao.InsertData(e);
	}

}
