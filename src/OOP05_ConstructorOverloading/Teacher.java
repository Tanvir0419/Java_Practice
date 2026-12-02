package OOP05_ConstructorOverloading;

public class Teacher
{
    String name, gender;
    int number;

    //Default constructor
    Teacher()
    {
        System.out.println("No Information");
    }

    Teacher(String n, String g)
    {
        name = n;
        gender = g;
    }

    Teacher(String n, String g, int p)
    {
        name = n;
        gender = g;
        number = p;
    }

    void displayInformation()
    {
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("Number: " + number);
    }
}
