package com.orm.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;

import com.orm.entity.Student;

public class StudentDao {
	@Autowired
	HibernateTemplate hibernateTemplate;

	public HibernateTemplate getHibernateTemplate() {
		return hibernateTemplate;
	}

	public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
		this.hibernateTemplate = hibernateTemplate;
	}
	
	//-------------------------------------------------------------------------
	@Transactional
	public void saveNewStudent(Student student){
		this.hibernateTemplate.save(student);
		
	}
	//-------------------------------------------------------
	//get single data
	public Student getSingleStudentDataById(int id){
		Student student=this.hibernateTemplate.get(Student.class, id);
		return student;
	}
	//---------------------------------------------------------------
	//get all data
	
	public List<Student> getAllStudentData(){
		List<Student> listOfStudent = this.hibernateTemplate.loadAll(Student.class);
		return listOfStudent;
	}
	//----------------------------------------------------------------
	//update
	@Transactional
	public void updateStudentData(Student student){
		this.hibernateTemplate.update(student);
	}
//----------------------------------------------------
	//delete
	@Transactional
	public void deleteStudentData(Student student){
		this.hibernateTemplate.delete(student);
	}
}
