package Factory_1;

public class PackageFactory 
{
     public TravelPackage create(PackageType type, String name) 
     {
        switch (type) 
        {
            case PackageType.LUXURY:
                return new Luxury(name);
            case PackageType.ADVENTURE:
                return new Adventure(name);
            default:
                return new Cultural(name);
        }
     }
}


