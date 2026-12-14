package Factory_1;

public abstract class TravelPackage 
{
    private String name;
    
    public TravelPackage(String name) 
    {
        this.name = name;
    }
    
    public abstract String getType();
    
    public void travel() 
    {
        System.out.println(name + ": " + getType());
    }
}
