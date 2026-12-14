package Factory_2;


public class Hotel extends Accommodation
{
    public Hotel(String name) {
        super(name);
    }

    public String getType() {
        return "Hotel";
    }
}
