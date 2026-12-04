package OOP20_Inheritance;
public class Person
{
    private String name;//also showing how to use private variable by making only name private.
    int age;
    public void setName(String name)
    {
        this.name = name;
    }
    public String getName()
    {
        return name;
    }
    void displayInformation1()
    {
        System.out.println("Name: " + getName());
        System.out.println("Age: " + age);
    }
}
