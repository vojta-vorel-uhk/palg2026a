package palg.Cviko11;

public class Person
{
    private final String name;
    private final byte[] picture;

    public Person(String name, byte[] picture)
    {
        this.name = name;
        this.picture = picture;
    }

    public String getName()
    {
        return name;
    }

    public byte[] getPicture()
    {
        return picture;
    }
}
