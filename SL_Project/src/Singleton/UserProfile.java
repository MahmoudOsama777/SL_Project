package Singleton;
import java.util.ArrayList;
import java.util.List;

public class UserProfile 
{
    private static UserProfile instance;
    private String name;
    
    private String preferences;
    private int loyaltyPoints;
    private List<Booking> history = new ArrayList<>();

    private UserProfile(String name)
    {
        this.name = name;
    }

    public static UserProfile getInstance(String name)
    {
        if (instance == null) 
        {
            instance = new UserProfile(name);
        }
        return instance;
    }

    public void setUser(String name, String preferences) 
    {
        this.name = name;
        this.preferences = preferences;
    }

    public void addPoints(int points) 
    {
        loyaltyPoints += points; 
    }

    public void addToHistory(Booking booking)
    {
        history.add(booking); 
    }

    public void showProfile() 
    {
        System.out.println("Name: " + name);
        System.out.println("Preferences: " + preferences);
        System.out.println("Loyalty points: " + loyaltyPoints);
        System.out.println("Booking history: " + history.toString());
    }
}