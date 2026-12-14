package Factory_1;

public class Adventure extends TravelPackage
{
    public Adventure(String name) 
    {
        super(name);
    }

    public String getType() {
        return "Adventure";
    }
    
}
