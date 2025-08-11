package com.myticket;

import java.io.Serializable;
import java.util.Random;

public class Ticket  implements Serializable
{
  private int ticketId;
  private int ticketCost;
  private String boardingPoint;
  private String destinationPoint;
  private int seatNo;
  private int distance;
  
  Random r=new Random();
  public Ticket() {}
   public Ticket(String boardingPoint, String destinationPoint, int seatNo,int distance) {
	this.ticketId=r.nextInt(1234567);
	this.distance=distance;
	this.ticketCost =getDistance() *2;
	this.boardingPoint = boardingPoint;
	this.destinationPoint = destinationPoint;
	this.seatNo = seatNo;

   }
public int getTicketCost() {
	return ticketCost;
}
public String getBoardingPoint() {
	return boardingPoint;
}
public void setBoardingPoint(String boardingPoint) {
	this.boardingPoint = boardingPoint;
}
public String getDestinationPoint() {
	return destinationPoint;
}
public void setDestinationPoint(String destinationPoint) {
	this.destinationPoint = destinationPoint;
}
public int getSeatNo() {
	return seatNo;
}
public void setSeatNo(int seatNo) {
	this.seatNo = seatNo;
}
public int getDistance() {
	return distance;
}
public void setDistance(int distance) {
	this.distance = distance;
}
public Random getR() {
	return r;
}
public void setR(Random r) {
	this.r = r;
}
public int getTicketId() {
	return ticketId;
}
   
public void setTicketId(int ticketId) {
	this.ticketId = ticketId;
}

@Override
public String toString() {
	return "TicketId=" + ticketId + "\n ticketCost=" + ticketCost + "\n boardingPoint=" + boardingPoint
			+ "\n destinationPoint=" + destinationPoint + "\n seatNo=" + seatNo + "\n distance=" + distance ;
}
public void displayTicketDetails()
{
	System.out.println("TicketId: "+getTicketId());
	System.out.println("Tickect Cost: "+getTicketCost());
	System.out.println("BordingPonint Point: "+getBoardingPoint());
	System.out.println("DestinationPoint: "+getDestinationPoint());
	System.out.println("SeatNo:"+getSeatNo());
}
   	

}
