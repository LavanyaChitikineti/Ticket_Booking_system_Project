package com.myapp;

import java.util.ArrayList;
import java.util.Scanner;

import com.myticket.Ticket;
import com.user.User;

public class MainClass
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		TicketMainClass t=new TicketMainClass();
		System.out.println(".......Welcome.........");
		System.out.println("1.Add User");
		System.out.println("2.Book Ticket");
		System.out.println("3.show user");
		System.out.println("4.Ticket Details");
		System.out.println("5.Change Boarding point");
		System.out.println("6.cancel Ticket");
		System.out.println("7.Remove User");
		System.out.println("8.Exit.......");
		//User u1=new User(1234,"lavanya",22,'F',809652248,new Ticket("HYd","Rjy",2,600));
		boolean start=true;
		while(start)
		{
			
			System.out.println("Enter choice");
			int choice=sc.nextInt();
			
			System.out.println("1.Add User");
			System.out.println("2.Book Ticket");
			System.out.println("3.show user");
			System.out.println("4.Ticket Details");
			System.out.println("5.Change Boarding point");
			System.out.println("6.cancel Ticket");
			System.out.println("7.Remove User");
			System.out.println("8.Exit.......");
		
		switch(choice)
		{
		case 1:
		{

			//public User(int userId, String userName, int age, char gender, long mobileNo) 
			System.out.println("Enter User Details...");
			System.out.println("Enter userId: ");
			int user_Id=sc.nextInt();
			System.out.println("Enter user Name: ");
			String userName=sc.next();
			System.out.println("Enter age ");
			int age=sc.nextInt();
			System.out.println("Enter Gender");
			char gender=sc.next().charAt(0);
			System.out.println("Enter Mobile Number");
			long mobile_number=sc.nextLong();
			User u=new User(user_Id,userName,age,gender,mobile_number);
			t.addUser(u);
		}
		break;
		case 2:
		{
			System.out.println("Enter user id");
			int userId=sc.nextInt();
			//Ticket(String boardingPoint, String destinationPoint, int seatNo,int distance)
			System.out.println("Enter Boarding point");
			String boardingPoint=sc.next();
			System.out.println("Enter Destination point");
			String destinationBoint=sc.next();
			System.out.println("Enter SeatNo");
			int seatNo=sc.nextInt();
			System.out.println("Enter Distance");
			int distance=sc.nextInt();
			Ticket t1=new Ticket(boardingPoint,destinationBoint,seatNo,distance);
			t.bookTickect(userId, t1);
		}
		break;
		case 3:
		{
		  t.showUser();
			
		}
		break;
		case 4:
		{
			System.out.println("Enter user id");
			int userId=sc.nextInt();
			t.showTicket(userId);	
		}
		break;
		case 5:
		{
			System.out.println("Enter user id");
			int userId=sc.nextInt();
			System.out.println("Enter TicketId");
			int ticket_id=sc.nextInt();
			System.out.println("Enter new Destination point");
			String newDestinationPoint=sc.next();
			t.chandBoardingPoint(userId, ticket_id,newDestinationPoint);
			
			
		}
		break;
		case 6:
		{
			System.out.println("Enter user id");
			int userId=sc.nextInt();
			System.out.println("Enter TicketId");
			int ticket_id=sc.nextInt();
			t.calcelTicket(userId, ticket_id);
			
		}
		break;
		case 7:
		{
			System.out.println("Enter user id");
			int userId=sc.nextInt();
			t.removeUser(userId);
		}
		break;
		case 8:
		{
			start=false;
			System.out.println("......Thank you......");
		}
		break;
		default:System.out.println("Enter Valid Choice....");
		
			   
		
		}
		}
		
	}

}
