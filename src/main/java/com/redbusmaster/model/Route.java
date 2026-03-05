package com.redbusmaster.model;

public class Route {

    private int routeId;
    private String source;
    private String destination;
    private int distanceKm;

    public Route(){}

    public Route(int routeId,String source,String destination,int distanceKm){
        this.routeId=routeId;
        this.source=source;
        this.destination=destination;
        this.distanceKm=distanceKm;
    }

    public int getRouteId(){ return routeId; }
    public void setRouteId(int routeId){ this.routeId=routeId; }

    public String getSource(){ return source; }
    public void setSource(String source){ this.source=source; }

    public String getDestination(){ return destination; }
    public void setDestination(String destination){ this.destination=destination; }

    public int getDistanceKm(){ return distanceKm; }
    public void setDistanceKm(int distanceKm){ this.distanceKm=distanceKm; }
}