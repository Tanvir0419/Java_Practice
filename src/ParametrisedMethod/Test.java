package ParametrisedMethod;
public class Test
{
    static void main()
    {
        Teacher teacher1 = new Teacher();
        teacher1.setInformation("Tanvir Hossain", "Male", 1977817102);
        teacher1.displayInformation();

        Teacher teacher2 = new Teacher();
        teacher2.setInformation("Tanvir", "Ma", 977817102);
        teacher2.displayInformation();
    }
}
