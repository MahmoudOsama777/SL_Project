package Factory_2;

public abstract class Accommodation 
{
    private String name;
    
    public Accommodation(String name) 
    {
        this.name = name;
    }
    
    public abstract String getType();
    
    public void accommod() 
    {
        System.out.println(name + ": " + getType());
    }
}
