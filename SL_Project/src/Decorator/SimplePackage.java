package Decorator;

public class SimplePackage implements TravelPackages 
{  
    public double cost() 
    {
        return 1000;
    }
    
    public String description() 
    {
        return "Simple Package";
    }
}
 