package Factory_2;


public class Hostel extends Accommodation
{
    public Hostel(String name) {
        super(name);
    }

    public String getType() {
        return "Hostel";
    }
}
