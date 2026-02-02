package com.learninglocators;

import java.util.Random;

public class RandomNo {
	
	public static void main(String[] args) {
		
		    Random r = new  Random();
		    int randomNo = r.nextInt(1000);  
		    String email = "amansingh"+randomNo+"@gmail.com";
		    System.out.println(email);
		    
	}

}
