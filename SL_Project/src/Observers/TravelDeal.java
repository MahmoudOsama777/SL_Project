package Observers;
import java.util.ArrayList;
import java.util.List;

public class TravelDeal implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private double price;

    public TravelDeal(double price) 
    {
        this.price = price;
    }

    public void setPrice(double price) 
    {
        this.price = price;
        notifyObservers();
    }

    public void addObserver(Observer observer)
    {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) 
    {
        observers.remove(observer);
    }

    public void notifyObservers() 
    {
        for (Observer observer : observers) 
        {
            observer.update("New Price is now $" + price);
        }
    }
}