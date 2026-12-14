package Proxy;

public class RealBookingService implements BookingService
{
    public RealBookingService()
    {
        System.out.println("Loading heavy report from server...");
    }
    
    public String getBooking() 
    {
        return "This is the heavy booking data...";
    }
}
