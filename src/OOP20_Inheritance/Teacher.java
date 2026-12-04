package OOP20_Inheritance;
public class Teacher extends Person// extends keyword adds the properties of another class.
{
    String qualification;

    void displayInformation2()
    {
        displayInformation1();
        System.out.println("Qualification: " + qualification);
    }
}
