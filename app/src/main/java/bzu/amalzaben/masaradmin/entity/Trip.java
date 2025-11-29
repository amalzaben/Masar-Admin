package bzu.amalzaben.masaradmin.entity;

import java.io.Serializable;

public class Trip implements Serializable {
    private int id;
    private String destination;
    private String fromLocation;
    private double price;
    private String date;
    private String startTime;
    private String endTime;
    private boolean includesLunch;
    private String description;
    private int imageResId;

    public Trip(int id, String destination, String fromLocation,
                double price, String date, String startTime,
                String endTime, boolean includesLunch,
                String description, int imageResId) {
        this.id = id;
        this.destination = destination;
        this.fromLocation = fromLocation;
        this.price = price;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.includesLunch = includesLunch;
        this.description = description;
        this.imageResId = imageResId;
    }

    public int getId() { return id; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getFromLocation() { return fromLocation; }
    public void setFromLocation(String fromLocation) { this.fromLocation = fromLocation; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }

    public boolean isIncludesLunch() { return includesLunch; }
    public void setIncludesLunch(boolean includesLunch) { this.includesLunch = includesLunch; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getImageResId() { return imageResId; }
    public void setImageResId(int imageResId) { this.imageResId = imageResId; }
}
