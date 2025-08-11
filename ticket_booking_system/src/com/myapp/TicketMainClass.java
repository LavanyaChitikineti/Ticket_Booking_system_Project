package com.myapp;

import java.util.ArrayList;
import java.util.Iterator;

import com.myticket.Ticket;
import com.user.User;

public class TicketMainClass
{
	ArrayList<User> user=new ArrayList<User>();
	ArrayList<Ticket> ticket=new ArrayList<Ticket>();
	//add user
	public void addUser(User u)
	{
		user.add(u);
		System.out.println(u.getUserName()+" is added Succussfully....");
	}
	//book ticket
	
	public void bookTickect(int userId,Ticket t)
	{
		if(user.isEmpty())
		{
			System.out.println("No Users are Added.....");
		}
		else
		{
		User u=getUserById(userId);
		if(u.getUserId()==userId)
		{
			ticket.add(t);
			System.out.println(u.getUserName()+" Ticked Booked....");
			System.out.println("Ticket Id :"+t.getTicketId());
		}
		else
		
			System.err.println("Invalid UserId.....");
		
		}
		
	}
	
	//getUserId
	public User getUserById(int userId)
	{
		if(user.isEmpty())
			System.out.println("No Users Present....");
		else
		{
			for(User u:user)
			{
				if(u.getUserId()==userId)
				{
					return u;
				}
			}
		}
		return null;
	}
	
	//show user
	public void showUser()
	{
		if(user.isEmpty())
			System.out.println("No user are Added....");
		else
		{
			for(User u:user)
			{
				u.displayUserDetails();
				System.out.println("----------------------------");
			}
			
		}
	}
	
	//show Tickets
		public void showTicket(int userId)
		{
			if(user.isEmpty())
				System.out.println("No users are Added...");
			else
			{
			if(ticket.isEmpty())
				System.out.println("No Tickets are Booked....");
			else
			{
				User u=getUserById(userId);
				if(u.getUserId()==userId)
				{
				for(Ticket t:ticket)
				{
					t.displayTicketDetails();
					System.out.println("----------------------------");
				}
				}
				
			}
			}
		}
		
//	//showSingleUser
//	public void showSingleUser(int userId)
//	{
//		if(user.isEmpty())
//			System.out.println("No user are Added....");
//		else
//		{
//				User u=getUserById(userId);
//				if(u.getUserId()==userId)
//				u.displayUserDetails();
//				for(Ticket t:ticket)
//				{
//					t.displayTicketDetails();
//				}
//			
//			
//		}
//	}
	
	  //getTicketId
		public Ticket getTicketById(int ticketId)
		{
			if(ticket.isEmpty())
				System.out.println("No Tickets Present....");
			else
			{
				for(Ticket t:ticket)
				{
					if(t.getTicketId()==ticketId)
					{
						return t;
					}
				}
			}
			return null;
		}
	
	//BordingPoint
	public void chandBoardingPoint(int userId,int ticketId,String newBoardingPoint)
	{
		if(user.isEmpty())
		{
			System.out.println("No User Added....");
		}
		else
		{
			if(ticket.isEmpty())
				System.out.println("No Tickets Are Booked...");
			else
			{
			User u=getUserById(userId);
			if(u.getUserId()==userId)
			{
				Ticket t=getTicketById(ticketId);
				if(t.getTicketId()==ticketId)
				{
					t.setBoardingPoint(newBoardingPoint);
					System.out.println("Bording point changed Successfully...");
					System.out.println("Bording point to: "+t.getBoardingPoint());
				}
				else
					System.out.println("Invalid Ticket....");
			}
			else
				System.out.println("Invalid UserId....");
		}
		}
			
	}
	
	//cancel Ticket
	public void calcelTicket(int userId,int ticketId)
	{
		if(user.isEmpty())
			System.out.println("No Users Are added...");
		else
		{

			if(ticket.isEmpty())
			{
				System.out.println("No Tickect are Present");
			}
			else
			{
			User u=getUserById(userId);
			if(u.getUserId()==userId)
			{
				Ticket t=getTicketById(ticketId);
				if(t.getTicketId()==ticketId)
				{
					ticket.remove(t);
					System.out.println("Ticket canclled Successfully......");
				}
				else
					System.out.println("Invalid Ticket ID");
			}
			else
			System.out.println("Invalid User....");
			}
			
		}
	}
	
	//remove user
	public void removeUser(int userId)
	{
		if(user.isEmpty())
			System.out.println("No Users Present....");
		else
		{
			User u=getUserById(userId);
			if(u.getUserId()==userId)
			{
				//user.remove(u);
				Iterator<User> itr=user.iterator();
				while(itr.hasNext())
				{
					User u1=itr.next();
					if(u1.getUserId()==userId)
					{
						itr.remove();
					}
				}
			}
			else
				System.out.println("Inavalid UserId....");
			
		}
		
	}
	
	
}
	


