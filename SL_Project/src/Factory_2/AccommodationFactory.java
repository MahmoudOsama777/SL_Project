package Factory_2;

public class AccommodationFactory 
{
     public Accommodation create(AccommodationType type, String name) 
     {
        switch (type) 
        {
            case AccommodationType.HOTEL:
                return new Hotel(name);
            case AccommodationType.HOSTEL:
                return new Hostel(name);
            default:
                return new Resort(name);
        }
     }
}


