package Factory_2;


public class Resort extends Accommodation
{
    public Resort(String name) {
        super(name);
    }

    public String getType() {
        return "Resort";
    }
}
