package com.tnsif_springcore2;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
  public static void main(String[] args) {
	  //loads the configuration file
	  ApplicationContext context = new ApplicationContext();
	  //call the getBean
	  College college = context.getBean("college", College.class);
	  college.showCollegeDetails();
  }
}


