package com.vcube.springbootproject02;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component	
@Primary
public class Laptop implements Computer {

	

	@Override
	public void getInformation() {
		// TODO Auto-generated method stub
		System.out.println("laptop");
	}

}
