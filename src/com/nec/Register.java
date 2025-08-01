package com.nec;

import java.lang.Runnable;
import java.util.Date;

public class Register implements Runnable { //the class which is defined by the user is called  user define class
	//error occur in register 
	//runnable is the predefine interface
	//it contain in java library
	public void run() {
		//non static method ,non  parameter method
		for(int i=1;i<=5;i++) {
			System.out.println("nec registration process"+new Date());
			//date is a util package
			//object creation the type is anonymous creation type object->new Date()
			try {
				Thread.sleep(2000);//1 ->1000milliseconds =1 sec
				
			}catch(Exception e){
				e.printStackTrace();
				
			}
			
		}
	}

	
}
