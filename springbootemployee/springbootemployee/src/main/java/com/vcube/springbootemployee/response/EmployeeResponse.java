package com.vcube.springbootemployee.response;

import lombok.Data;

@Data
public class EmployeeResponse {
//	private int eid;

	private String ename;

	private String edept;

	private long epno;

	AddressResponse addressResponse;
}
