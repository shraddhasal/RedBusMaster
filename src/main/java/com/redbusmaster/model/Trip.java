package com.redbusmaster.model;

public class Trip {

    private int tripId;
    private int busId;
    private int routeId;
    private String departureTime;
    private String arrivalTime;
    private double fare;

    public Trip(){}

    public Trip(int tripId,int busId,int routeId,String departureTime,String arrivalTime,double fare){
        this.tripId=tripId;
        this.busId=busId;
        this.routeId=routeId;
        this.departureTime=departureTime;
        this.arrivalTime=arrivalTime;
        this.fare=fare;
    }

    public int getTripId(){ return tripId; }
    public void setTripId(int tripId){ this.tripId=tripId; }

    public int getBusId(){ return busId; }
    public void setBusId(int busId){ this.busId=busId; }

    public int getRouteId(){ return routeId; }
    public void setRouteId(int routeId){ this.routeId=routeId; }

    public String getDepartureTime(){ return departureTime; }
    public void setDepartureTime(String departureTime){ this.departureTime=departureTime; }

    public String getArrivalTime(){ return arrivalTime; }
    public void setArrivalTime(String arrivalTime){ this.arrivalTime=arrivalTime; }

    public double getFare(){ return fare; }
    public void setFare(double fare){ this.fare=fare; }
}