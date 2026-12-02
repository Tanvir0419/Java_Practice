package OOP04_ParametrisedConstructor;

public class test
{
    static void main()
    {
        //Initialize object at the same time of defining and creating object using contructor
        Teacher teacher1 = new Teacher("Tanvir", "male", 1977817102);
        teacher1.displayInformation();
    }
}
