package com.pack1;

public class Student {
int st_id;
String st_name;
public int getSt_id() {
	return st_id;
}
public void setSt_id(int st_id) {
	this.st_id = st_id;
}
@Override
public String toString() {
	return "Student [st_id=" + st_id + ", st_name=" + st_name + "]";
}
public String getSt_name() {
	return st_name;
}
public void setSt_name(String st_name) {
	this.st_name = st_name;
}
}
