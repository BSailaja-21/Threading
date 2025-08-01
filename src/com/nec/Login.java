package com.nec;
import java.util.Date;

public class Login implements Runnable {

	public static void main(String[] args) {
		

	}

	@Override
	public void run() {
		for(int i=1;i<=5;i++) {
			System.out.println("rvrjc Login process" + new Date());
			try {
				Thread.sleep(2000);
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
		
	}

}
