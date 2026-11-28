package ParametrisedConstructor;

public class Teacher
{
    String name, gender;
    int number;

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
