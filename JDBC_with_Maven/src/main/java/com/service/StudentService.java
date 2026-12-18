package com.service;

import com.dao.StudentDao;
import com.pojo.Student;

public class StudentService {

	public void insertData(Student std) throws Exception {
		StudentDao ss = new StudentDao();
		ss.insertData(std);
	}

}
