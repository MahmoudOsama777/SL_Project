package Factory_1;

public class Luxury extends TravelPackage
{

    public Luxury(String name) 
    {
        super(name);
    }

    public String getType() {
        return "Luxury";
    }
}
