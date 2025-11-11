package com.orm;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.orm.dao.StudentDao;
import com.orm.entity.Student;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext apc = new ClassPathXmlApplicationContext("config.xml");
      StudentDao dao =(StudentDao) apc.getBean("studentDao");
//      //save
     // Student student= new Student(103,"Sonu","Mumai",56);
      //dao.saveNewStudent(student);
      
      //----------------------------------------------------------------
//      //get single data
//      Student s = dao.getSingleStudentDataById(102);
//      System.out.println(s.getId()+" "+s.getName()+" "+s.getCity()+" "+s.getMarks());
      

      //----------------------------------------------------------------
      //get all
//      List<Student> listOfstudent = dao.getAllStudentData();
//      for(Student s:listOfstudent){
//    	  System.out.println(s);
//    	  
    //}
    	//----------------------------------------------------------------
    	  //first get data then update
//    	 Student st= dao.getSingleStudentDataById(101);
//    	 st.setCity("pandu");
//    	  dao.updateStudentData(st);
//    	  
    	  //--------------------------------------------------------
    	  //delete
    	  //first get then delete
    	 Student st= dao.getSingleStudentDataById(103);
    	 dao.deleteStudentData(st);
    	  
      }
      
      
      
      
    }

