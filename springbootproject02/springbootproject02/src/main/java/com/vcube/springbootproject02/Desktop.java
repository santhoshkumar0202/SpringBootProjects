package com.vcube.springbootproject02;

import org.springframework.stereotype.Component;

@Component	
public class Desktop implements Computer {

	@Override
	public void getInformation() {
		System.out.println("desktop");
	}

}
