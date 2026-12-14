package Decorator;

public abstract class BookingDecorator implements TravelPackages
{
    protected TravelPackages travelPackage;
    
    public BookingDecorator(TravelPackages booking) 
    {
        this.travelPackage = booking;
    }
    
    public double cost() {
        return travelPackage.cost();
    }

    public String description()
    {
        return travelPackage.description();
    }
}
