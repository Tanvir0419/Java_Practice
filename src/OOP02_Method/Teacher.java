package OOP02_Method;

public class Teacher
{
    String name, gender;
    int number;

    //using method for efficiency in printing
    void displayInformation()
    {
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("Number: " + number);
    }
}
