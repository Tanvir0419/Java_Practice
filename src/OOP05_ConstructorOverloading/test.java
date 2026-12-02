package OOP05_ConstructorOverloading;

public class test
{
    static void main()
    {
        Teacher teacher1 = new Teacher();
        Teacher teacher2 = new Teacher("Tanvir", "Male");
        teacher2.displayInformation();
        Teacher teacher3 = new Teacher("Hossain", "Male", 1977817102);
        teacher3.displayInformation();
    }
}
