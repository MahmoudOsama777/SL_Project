package Singleton;

public class Booking 
{
    private static Booking instance;
    private String name;

    private Booking(String name)
    {
        this.name = name;
    }

    public static Booking getInstance(String name) {
        if (instance == null) {
            instance = new Booking(name);
        }
        return instance;
    }

    public void bookFlight(String from, String to, double price) {
        System.out.println("Flight " + this.name + from + " => " + to + " Price: " + price);
    }

    public void bookHotel(int nights, double pricePerNight) {
        System.out.println("Hotel " + this.name + " (" + nights + " nights) Total Price: " + nights * pricePerNight);
    }

    public void bookPackage(String from, String to, int nights, double total) {
        System.out.println("Package " + from + " => " + to + " + " + this.name + " (" + nights + " nights) Total Price: " + total);
    }
}