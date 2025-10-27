package edu.monmouth.lab1;

public class Person {
	
	// private field
	private String name;
	
	// Default constructor
	public Person() {
		
		name = "";
		
	}
	
	public Person(String name) {
		
		this.name = name;
		
	}
	
	public String getName() {
		
		return name;
		
	}
	
	public void setName(String name) {
		
		this.name = name;
		
	}
	
	public boolean isNameLong() {
		
		if (name == null) return false;
		return name.length() >= 7;
		
	}
	
	
	
	
	
	
}//class