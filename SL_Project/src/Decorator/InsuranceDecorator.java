package Decorator;

public class InsuranceDecorator extends BookingDecorator 
{
    public InsuranceDecorator(TravelPackages travelPackage)
    {
        super(travelPackage);
    }
    
    public double cost() {
        return travelPackage.cost() + 80;
    }

    public String description() {
        return travelPackage.description() + ", Insurance";
    }
}