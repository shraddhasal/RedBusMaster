package com.redbusmaster.model;

public class Seat {

    private int seatId;
    private int tripId;
    private String seatNumber;
    private String status;

    public Seat(){}

    public Seat(int seatId,int tripId,String seatNumber,String status){
        this.seatId=seatId;
        this.tripId=tripId;
        this.seatNumber=seatNumber;
        this.status=status;
    }

    public int getSeatId(){ return seatId; }
    public void setSeatId(int seatId){ this.seatId=seatId; }

    public int getTripId(){ return tripId; }
    public void setTripId(int tripId){ this.tripId=tripId; }

    public String getSeatNumber(){ return seatNumber; }
    public void setSeatNumber(String seatNumber){ this.seatNumber=seatNumber; }

    public String getStatus(){ return status; }
    public void setStatus(String status){ this.status=status; }
}