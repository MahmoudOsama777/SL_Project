package sl_project;

import Decorator.GuidedTourDecorator;
import Decorator.InsuranceDecorator;
import Decorator.SimplePackage;
import Decorator.TravelPackages;
import Factory_1.PackageFactory;
import Factory_1.PackageType;
import Factory_1.TravelPackage;
import Factory_2.Accommodation;
import Factory_2.AccommodationFactory;
import Factory_2.AccommodationType;
import Observers.Customer;
import Observers.Observer;
import Observers.TravelDeal;
import Proxy.BookingProxy;
import Proxy.BookingService;
import Singleton.UserProfile;
import Singleton.Booking;

public class SL_Project 
{
    public static void main(String[] args) 
    {
        // Singleton
        Booking booking1 = Booking.getInstance("booking-1");
        Booking booking2 = Booking.getInstance("booking-2");
        
        UserProfile userProfile1 = UserProfile.getInstance("profile-1");  
        UserProfile userProfile2 = UserProfile.getInstance("profile-2");  
        
        System.out.println(booking1 == booking2);
        System.out.println(userProfile1 == userProfile2);
        System.out.println("");
        
        //Factory_1
        
        PackageFactory  packageFactory = new PackageFactory();
        
        TravelPackage[] packages = 
        {
            packageFactory.create(PackageType.LUXURY, "T1"),
            packageFactory.create(PackageType.ADVENTURE, "T2"),
            packageFactory.create(PackageType.CULTURAL, "T3")
        };
        
        for (TravelPackage t : packages) t.travel();
        System.out.println("");
        
        //Factory_2
        
        AccommodationFactory accommodationFactory = new AccommodationFactory();
        
        Accommodation[] accommodations = 
        {
            accommodationFactory.create(AccommodationType.HOTEL, "A1"),
            accommodationFactory.create(AccommodationType.HOSTEL, "A2"),
            accommodationFactory.create(AccommodationType.RESORT, "A3")
        };
        
        for (Accommodation a : accommodations) a.accommod();
        System.out.println("");
        
        // Proxy
        
        BookingService booking = new BookingProxy(true);
        System.out.println(booking.getBooking());
        System.out.println(booking.getBooking());
        System.out.println("");
            
        // Decorator
        
        TravelPackages simplePackage  = new SimplePackage();
        System.out.println(simplePackage.description() + " = $" + simplePackage.cost());
        
        simplePackage = new GuidedTourDecorator(simplePackage);
        simplePackage = new InsuranceDecorator(simplePackage);
        
        System.out.println(simplePackage.description() + " = $" + simplePackage.cost());
        System.out.println("");
        // Observer
        
        TravelDeal travelDeal = new TravelDeal(800); 
        
        Customer customer1 = new Customer("Ahmed");
        Customer customer2 = new Customer("Khaled");
        
         travelDeal.addObserver(customer1);
        travelDeal.addObserver(customer2);

        travelDeal.setPrice(700);

        travelDeal.removeObserver(customer2);

        travelDeal.setPrice(650);
    }
}
