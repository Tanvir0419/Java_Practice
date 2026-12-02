package OOP03_ParametrisedMethod;
public class Teacher
{
    String name, gender;
    int number;

    //parametrised method to make program more efficient
    void setInformation(String n, String g, int p)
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
