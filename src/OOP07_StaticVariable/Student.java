package OOP07_StaticVariable;

public class Student
{
    //static variable applies to every object
    static String universityName = "AUST";
    String name;
    int id;

    //constructor
    Student(String n, int i)
    {
        name = n;
        id = i;
    }

    //method
    void displayInformation()
    {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("University Name: " + universityName);
    }
}
