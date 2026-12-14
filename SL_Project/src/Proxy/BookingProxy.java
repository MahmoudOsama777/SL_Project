package Proxy;

public class BookingProxy implements BookingService
{
    private RealBookingService realBookingService;
    
    private String cachedData;
    
    private boolean isLoggedIn;

    public BookingProxy(boolean isLoggedIn)
    {
        this.isLoggedIn = isLoggedIn;
    }
    
    public String getBooking() 
    {
       if (!isLoggedIn) 
       {
           return "Access Denied! Please login first.";
       }
 
       if (cachedData != null) 
       {
           return "From Cache: " + cachedData;
       }

       if (realBookingService == null) 
       {
           realBookingService = new RealBookingService();
       }
       
       cachedData = realBookingService.getBooking();   
       return cachedData;
    }
}
