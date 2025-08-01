package com.test;

import com.nec.Login;
import com.nec.Register;



public class ThreadDemo {

	public static void main(String[] args) {
		//create object for user defined class
		Register r= new Register();
		//import  package from register class package
		Login l=new Login();
		//import package from register class package
		Thread t1=new Thread(r);
		Thread t2=new Thread(l);
		//pass reference of user define class while creating thread to provide parameters(r,l)
		t1.start();
		t2.start();
		
	}

}
