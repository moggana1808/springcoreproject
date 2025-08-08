package com.tnsif.Spring_core_1;

import org.Springframework.context.ApplicationContext;
import org.Springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main( String[] args ){
        	
    	ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

    	
    	Vehicle  vechicle = (Vehicle) context.getBean("carBean");
    	vechicle.ride();
    	
    	Vehicle vec = (Vehicle) context.getBean("bikeBean");
    	vec.ride();
}
}