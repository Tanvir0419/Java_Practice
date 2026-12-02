package OOP04_ParametrisedConstructor;

public class Teacher
{
    String name, gender;
    int number;

    //Constructor is a special type of method which  don't have return type, don't need to call from test, and it'll always be named exactly as class name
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
