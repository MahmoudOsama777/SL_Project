package Decorator;

public class GuidedTourDecorator extends BookingDecorator 
{
    public GuidedTourDecorator(TravelPackages travelPackage) 
    {
        super(travelPackage);
    }

    public double cost() 
    {
        return travelPackage.cost() + 200;
    }
    
    public String description() 
    {
        return travelPackage.description() + ", Guided Tour";
    }
}