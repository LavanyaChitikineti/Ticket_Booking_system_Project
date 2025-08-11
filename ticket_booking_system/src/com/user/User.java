package com.user;

import java.io.Serializable;

import com.myticket.Ticket;

public class User implements Serializable
{
	private int userId;
	private String userName;
	private int age;
	private char gender;
	private long mobileNo;
	private Ticket t;
	 
	public User() {}
	

	public User(int userId, String userName, int age, char gender, long mobileNo) {
		
		this.userId = userId;
		this.userName = userName;
		this.age = age;
		this.gender = gender;
		this.mobileNo = mobileNo;
		
	}


	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public long getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}

	public int getUserId() {
		return userId;
	}

	public char getGender() {
		return gender;
	}
	
	
	@Override
	public String toString() {
		return "User userId=" + userId + "\n userName=" + userName + "\n age=" + age + "\n gender=" + gender
				+ "\n mobileNo=" + mobileNo ;
	}


	public void displayUserDetails()
	{
		System.out.println("User Id: "+getUserId());
		System.out.println("User Name: "+getUserName());
		System.out.println("User Age: "+getAge());
		System.out.println("Gender: "+getGender());
		System.out.println("Mobile No: "+getMobileNo());
		//t.displayTicketDetails();
	}
    
    
}
